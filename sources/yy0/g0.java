package yy0;

import android.content.Context;
import com.tencent.mm.platformtools.ExportFileUtil;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public class g0 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f440415d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f440416e;

    public g0(Context context, String str) {
        this.f440415d = context;
        this.f440416e = str;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return ExportFileUtil.d(this.f440415d, this.f440416e, null, null);
    }
}
