package yt1;

import android.content.Context;
import b43.q;
import bv4.w;
import j23.e0;
import kotlin.jvm.internal.o;
import p23.r0;

@cv4.b
/* loaded from: classes8.dex */
public final class f extends w implements fk0.f {

    /* renamed from: d, reason: collision with root package name */
    public e f439351d;

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        o.g(context, "context");
        super.onAccountReleased(context);
        synchronized (this) {
            af0.c.b("MagicFinderEmojiService", "destroyBiz", new Object[0]);
            e eVar = this.f439351d;
            if (eVar != null) {
                e0 e0Var = eVar.f221844f;
                if (e0Var != null) {
                    ((r0) e0Var).n();
                }
                q qVar = eVar.f221845g;
                if (qVar != null) {
                    qVar.b();
                }
                eVar.f221844f = null;
                eVar.f221845g = null;
            }
            this.f439351d = null;
        }
    }
}
