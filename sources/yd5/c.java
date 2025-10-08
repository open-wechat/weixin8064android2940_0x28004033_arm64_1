package yd5;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes11.dex */
public class c extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final String f435019a;

    public c(String str, Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f435019a = str;
    }

    @Override // android.os.Handler
    public String toString() {
        return this.f435019a;
    }
}
