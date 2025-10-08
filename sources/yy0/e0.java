package yy0;

import android.content.Context;
import com.tencent.mm.platformtools.ExportFileUtil;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public class e0 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f440398d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f440399e;

    public e0(Context context, String str) {
        this.f440398d = context;
        this.f440399e = str;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return ExportFileUtil.b(this.f440398d, this.f440399e, null);
    }
}
