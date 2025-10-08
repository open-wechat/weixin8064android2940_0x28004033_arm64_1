package zc;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f443446d;

    public s(w wVar) {
        this.f443446d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar = this.f443446d;
        if (((Activity) wVar.f443457b).isFinishing()) {
            return;
        }
        Context applicationContext = wVar.f443457b.getApplicationContext();
        Class clsC = wVar.c();
        ConcurrentHashMap concurrentHashMap = q0.f443441a;
        o0 o0Var = new o0(applicationContext, clsC);
        if (!TextUtils.isEmpty(null)) {
            o0Var.j(null);
        }
        ConcurrentHashMap concurrentHashMap2 = q0.f443441a;
        concurrentHashMap2.put(Integer.valueOf(o0Var.hashCode()), o0Var);
        m2.j(q0.class.getSimpleName(), "preload, url: %s, holding size: %d", null, Integer.valueOf(concurrentHashMap2.size()));
        wVar.f443463h = Integer.valueOf(o0Var.hashCode());
    }
}
