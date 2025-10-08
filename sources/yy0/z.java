package yy0;

import android.content.Context;

/* loaded from: classes6.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f440516d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f440517e;

    public z(Context context, String str) {
        this.f440516d = context;
        this.f440517e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(this.f440516d, this.f440517e, 1).show();
    }
}
