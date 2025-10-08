package yy0;

import android.content.Context;
import com.tencent.mm.platformtools.ExportFileUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public class u implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f440490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f440491e;

    public u(Context context, String str) {
        this.f440490d = context;
        this.f440491e = str;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        Executor executor = ExportFileUtil.f68221a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f440491e);
        arrayList.add(this.f440490d);
        Object obj = new Object();
        Collections.reverse(arrayList);
        return (String) ie0.a.k(obj, arrayList.toArray(), "com/tencent/mm/platformtools/ExportFileUtil", "exportToPublicDownloadDir", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "com/tencent/mm/platformtools/ExportFileUtil", "exportToPublicDownloadDirImpl", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;");
    }
}
