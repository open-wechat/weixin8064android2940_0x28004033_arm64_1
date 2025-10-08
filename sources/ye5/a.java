package ye5;

import android.content.Context;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;
import java.io.IOException;

/* loaded from: classes11.dex */
public class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f435259a;

    public a(Context context) {
        this.f435259a = context;
    }

    @Override // ye5.c
    public void a(File file, int i16) throws IOException {
        ShareTinkerLog.i("Tinker.DefaultLoadReporter", "patch loadReporter onLoadPackageCheckFail: load patch package check fail file path: %s, errorCode: %d", file.getAbsolutePath(), Integer.valueOf(i16));
        j();
    }

    @Override // ye5.c
    public void b(int i16, Throwable th6) {
        ShareTinkerLog.i("Tinker.DefaultLoadReporter", "patch loadReporter onLoadInterpret: type: %d, throwable: %s", Integer.valueOf(i16), th6);
        if (i16 == 0) {
            ShareTinkerLog.i("Tinker.DefaultLoadReporter", "patch loadReporter onLoadInterpret ok", new Object[0]);
        } else if (i16 == 1) {
            ShareTinkerLog.e("Tinker.DefaultLoadReporter", "patch loadReporter onLoadInterpret fail, can get instruction set from existed oat file", new Object[0]);
        } else if (i16 == 2) {
            ShareTinkerLog.e("Tinker.DefaultLoadReporter", "patch loadReporter onLoadInterpret fail, command line to interpret return error", new Object[0]);
        }
        k();
    }

    @Override // ye5.c
    public void c(File file, int i16, long j16) {
        ShareTinkerLog.i("Tinker.DefaultLoadReporter", "patch loadReporter onLoadResult: patch load result, path:%s, code: %d, cost: %dms", file.getAbsolutePath(), Integer.valueOf(i16), Long.valueOf(j16));
    }

    @Override // ye5.c
    public void d(File file, int i16) throws IOException {
        ShareTinkerLog.i("Tinker.DefaultLoadReporter", "patch load Reporter onLoadFileMd5Mismatch: patch file md5 mismatch file: %s, fileType: %d", file.getAbsolutePath(), Integer.valueOf(i16));
        j();
    }

    @Override // ye5.c
    public void e(Throwable th6, int i16) throws Throwable {
        Context context = this.f435259a;
        if (i16 == -4) {
            ShareTinkerLog.i("Tinker.DefaultLoadReporter", "patch loadReporter onLoadException: patch load unCatch exception: %s", th6);
            ShareTinkerInternals.setTinkerDisableWithSharedPreferences(context);
            ShareTinkerLog.i("Tinker.DefaultLoadReporter", "unCaught exception disable tinker forever with sp", new Object[0]);
            String strCheckTinkerLastUncaughtCrash = SharePatchFileUtil.checkTinkerLastUncaughtCrash(context);
            if (!ShareTinkerInternals.isNullOrNil(strCheckTinkerLastUncaughtCrash)) {
                SharePatchFileUtil.safeDeleteFile(SharePatchFileUtil.getPatchLastCrashFile(context));
                ShareTinkerLog.e("Tinker.DefaultLoadReporter", "tinker uncaught real exception:" + strCheckTinkerLastUncaughtCrash, new Object[0]);
            }
        } else if (i16 == -3) {
            if (th6.getMessage().contains(ShareConstants.CHECK_RES_INSTALL_FAIL)) {
                ShareTinkerLog.e("Tinker.DefaultLoadReporter", "patch loadReporter onLoadException: tinker res check fail:" + th6.getMessage(), new Object[0]);
            } else {
                ShareTinkerLog.i("Tinker.DefaultLoadReporter", "patch loadReporter onLoadException: patch load resource exception: %s", th6);
            }
            ShareTinkerInternals.setTinkerDisableWithSharedPreferences(context);
            ShareTinkerLog.i("Tinker.DefaultLoadReporter", "res exception disable tinker forever with sp", new Object[0]);
        } else if (i16 == -2) {
            if (th6.getMessage().contains(ShareConstants.CHECK_DEX_INSTALL_FAIL)) {
                ShareTinkerLog.e("Tinker.DefaultLoadReporter", "patch loadReporter onLoadException: tinker dex check fail:" + th6.getMessage(), new Object[0]);
            } else {
                ShareTinkerLog.i("Tinker.DefaultLoadReporter", "patch loadReporter onLoadException: patch load dex exception: %s", th6);
            }
            ShareTinkerInternals.setTinkerDisableWithSharedPreferences(context);
            ShareTinkerLog.i("Tinker.DefaultLoadReporter", "dex exception disable tinker forever with sp", new Object[0]);
        } else if (i16 == -1) {
            ShareTinkerLog.i("Tinker.DefaultLoadReporter", "patch loadReporter onLoadException: patch load unknown exception: %s", th6);
        }
        ShareTinkerLog.e("Tinker.DefaultLoadReporter", "tinker load exception, welcome to submit issue to us: https://github.com/Tencent/tinker/issues", new Object[0]);
        ShareTinkerLog.printErrStackTrace("Tinker.DefaultLoadReporter", th6, "tinker load exception", new Object[0]);
        af5.b.c(context).f2952j = 0;
        j();
    }

    @Override // ye5.c
    public void f(File file, int i16, boolean z16) throws IOException {
        ShareTinkerLog.i("Tinker.DefaultLoadReporter", "patch loadReporter onLoadFileNotFound: patch file not found: %s, fileType: %d, isDirectory: %b", file.getAbsolutePath(), Integer.valueOf(i16), Boolean.valueOf(z16));
        if (i16 == 4) {
            k();
        } else {
            j();
        }
    }

    @Override // ye5.c
    public void g(String str, String str2, File file) throws IOException {
        ShareTinkerLog.i("Tinker.DefaultLoadReporter", "patch loadReporter onLoadPatchInfoCorrupted: patch info file damage: %s, from version: %s to version: %s", file.getAbsolutePath(), str, str2);
        j();
    }

    @Override // ye5.c
    public void h(File file, int i16) {
        ShareTinkerLog.i("Tinker.DefaultLoadReporter", "patch loadReporter onLoadPatchListenerReceiveFail: patch receive fail: %s, code: %d", file.getAbsolutePath(), Integer.valueOf(i16));
    }

    @Override // ye5.c
    public void i(String str, String str2, File file, String str3) throws Throwable {
        ShareTinkerLog.i("Tinker.DefaultLoadReporter", "patch loadReporter onLoadPatchVersionChanged: patch version change from " + str + " to " + str2, new Object[0]);
        if (str == null || str2 == null || str.equals(str2)) {
            return;
        }
        Context context = this.f435259a;
        if (af5.b.c(context).f2950h) {
            bf5.c.b(context).d(str2);
        }
    }

    public void j() throws IOException {
        af5.b.c(this.f435259a).a();
    }

    public boolean k() {
        File file;
        Context context = this.f435259a;
        af5.b bVarC = af5.b.c(context);
        if (!bVarC.f2950h || (file = bVarC.f2953k.f2961g) == null || !bf5.c.b(context).c(SharePatchFileUtil.getMD5(file))) {
            return false;
        }
        ShareTinkerLog.i("Tinker.DefaultLoadReporter", "try to repair oat file on patch process", new Object[0]);
        af5.d.a(context, file.getAbsolutePath());
        return true;
    }
}
