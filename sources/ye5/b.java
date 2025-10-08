package ye5;

import android.content.Context;
import android.content.Intent;
import com.tencent.tinker.lib.service.TinkerPatchService;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.ShareIntentUtil;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class b implements d {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f435260b;

    /* renamed from: a, reason: collision with root package name */
    public final Context f435261a;

    public b(Context context) {
        this.f435261a = context;
    }

    @Override // ye5.d
    public void a(File file, File file2, String str, int i16) {
        ShareTinkerLog.i("Tinker.DefaultPatchReporter", "patchReporter onPatchTypeExtractFail: file extract fail type: %s, path: %s, extractTo: %s, filename: %s", ShareTinkerInternals.getTypeString(i16), file.getPath(), file2.getPath(), str);
        af5.b.c(this.f435261a).b(file);
    }

    @Override // ye5.d
    public void b(File file, List list, Throwable th6) {
        ShareTinkerLog.i("Tinker.DefaultPatchReporter", "patchReporter onPatchDexOptFail: dex opt fail path: %s, dex size: %d", file.getAbsolutePath(), Integer.valueOf(list.size()));
        ShareTinkerLog.printErrStackTrace("Tinker.DefaultPatchReporter", th6, "onPatchDexOptFail:", new Object[0]);
        if (!th6.getMessage().contains(ShareConstants.CHECK_DEX_OAT_EXIST_FAIL) && !th6.getMessage().contains(ShareConstants.CHECK_DEX_OAT_FORMAT_FAIL)) {
            af5.b.c(this.f435261a).b(file);
            return;
        }
        f435260b = true;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SharePatchFileUtil.safeDeleteFile((File) it.next());
        }
    }

    @Override // ye5.d
    public void c(File file, SharePatchInfo sharePatchInfo, String str) {
        ShareTinkerLog.i("Tinker.DefaultPatchReporter", "patchReporter onPatchVersionCheckFail: patch version exist. path: %s, version: %s", file.getAbsolutePath(), str);
    }

    @Override // ye5.d
    public void d(File file, int i16) {
        ShareTinkerLog.i("Tinker.DefaultPatchReporter", "patchReporter onPatchPackageCheckFail: package check failed. path: %s, code: %d", file.getAbsolutePath(), Integer.valueOf(i16));
        if (i16 == -3 || i16 == -4 || i16 == -8) {
            af5.b.c(this.f435261a).b(file);
        }
    }

    @Override // ye5.d
    public void e(File file, String str, String str2) throws IOException {
        ShareTinkerLog.i("Tinker.DefaultPatchReporter", "patchReporter onPatchInfoCorrupted: patch info is corrupted. old: %s, new: %s", str, str2);
        af5.b.c(this.f435261a).a();
    }

    @Override // ye5.d
    public void f(File file, Throwable th6) {
        ShareTinkerLog.i("Tinker.DefaultPatchReporter", "patchReporter onPatchException: patch exception path: %s, throwable: %s", file.getAbsolutePath(), th6.getMessage());
        ShareTinkerLog.e("Tinker.DefaultPatchReporter", "tinker patch exception, welcome to submit issue to us: https://github.com/Tencent/tinker/issues", new Object[0]);
        ShareTinkerLog.printErrStackTrace("Tinker.DefaultPatchReporter", th6, "tinker patch exception", new Object[0]);
        Context context = this.f435261a;
        af5.b.c(context).f2952j = 0;
        af5.b.c(context).b(file);
    }

    @Override // ye5.d
    public void g(File file, boolean z16, long j16) {
        ShareTinkerLog.i("Tinker.DefaultPatchReporter", "patchReporter onPatchResult: patch all result path: %s, success: %b, cost: %d", file.getAbsolutePath(), Boolean.valueOf(z16), Long.valueOf(j16));
        if (f435260b) {
            return;
        }
        File file2 = bf5.c.b(this.f435261a).f15076b;
        if (file2.exists()) {
            SharePatchFileUtil.safeDeleteFile(file2);
        }
    }

    @Override // ye5.d
    public void h(Intent intent) throws Throwable {
        bf5.b bVar;
        ShareTinkerLog.i("Tinker.DefaultPatchReporter", "patchReporter onPatchServiceStart: patch service start", new Object[0]);
        f435260b = false;
        bf5.c cVarB = bf5.c.b(this.f435261a);
        cVarB.getClass();
        if (intent == null) {
            ShareTinkerLog.e("Tinker.UpgradePatchRetry", "onPatchServiceStart intent is null, just return", new Object[0]);
            return;
        }
        xe5.a aVar = TinkerPatchService.f202157d;
        String stringExtra = ShareIntentUtil.getStringExtra(intent, "patch_path_extra");
        if (stringExtra == null) {
            ShareTinkerLog.w("Tinker.UpgradePatchRetry", "onPatchServiceStart patch path is null, just return", new Object[0]);
            return;
        }
        File file = new File(stringExtra);
        String md52 = SharePatchFileUtil.getMD5(file);
        if (md52 == null) {
            ShareTinkerLog.w("Tinker.UpgradePatchRetry", "onPatchServiceStart patch md5 is null, just return", new Object[0]);
            return;
        }
        File file2 = cVarB.f15075a;
        if (file2.exists()) {
            bVar = bf5.b.a(file2);
            String str = bVar.f15072a;
            if (str == null || bVar.f15073b == null || !md52.equals(str)) {
                cVarB.a(file);
                bVar.f15072a = md52;
                bVar.f15073b = "1";
            } else {
                int i16 = Integer.parseInt(bVar.f15073b);
                if (i16 >= 20) {
                    SharePatchFileUtil.safeDeleteFile(cVarB.f15076b);
                    ShareTinkerLog.w("Tinker.UpgradePatchRetry", "onPatchServiceStart retry more than max count, delete retry info file!", new Object[0]);
                    return;
                }
                bVar.f15073b = String.valueOf(i16 + 1);
            }
        } else {
            cVarB.a(file);
            bVar = new bf5.b(md52, "1");
        }
        bf5.b.b(file2, bVar);
    }
}
