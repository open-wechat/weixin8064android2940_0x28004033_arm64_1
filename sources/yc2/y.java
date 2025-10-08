package yc2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.xv5;

/* loaded from: classes9.dex */
public final class y implements jy1.e {

    /* renamed from: a */
    public final /* synthetic */ a0 f434698a;

    public y(a0 a0Var) {
        this.f434698a = a0Var;
    }

    @Override // jy1.e
    public void a(Object obj, px1.h hVar, View view) {
    }

    @Override // jy1.e
    public void b(Object obj, px1.h hVar, View view) {
        if (hVar == null) {
            return;
        }
        xv5 xv5Var = hVar.f331673a;
        String str = xv5Var.f414685y;
        int i16 = hVar.f331674b;
        String feedId = xv5Var.f414667d;
        kotlin.jvm.internal.o.f(feedId, "feedId");
        long jE1 = x8.E1(hVar.f331673a.f414667d);
        long jE12 = x8.E1(hVar.f331675c);
        a0 a0Var = this.f434698a;
        u1 u1Var = a0Var.f433718j;
        String str2 = a0Var.f433719k;
        String str3 = hVar.f331673a.A;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = str3;
        c0 c0Var = hVar.f331676d == 1 ? c0.f433765e : c0.f433766f;
        l3[] l3VarArr = l3.f434084d;
        String str5 = hVar.f331682j;
        String talkerUsername = hVar.f331683k;
        kotlin.jvm.internal.o.f(talkerUsername, "talkerUsername");
        long jE13 = x8.E1(hVar.f331673a.f414667d);
        int iD1 = x8.D1(a0Var.f433719k, 0);
        String gmsgId = hVar.f331684l;
        kotlin.jvm.internal.o.f(gmsgId, "gmsgId");
        d0 d0Var = new d0(null, str, i16, feedId, jE1, jE12, u1Var, str2, -1, str4, c0Var, true, true, 1, null, null, null, str5, 0L, talkerUsername, 0, jE13, iD1, gmsgId, null, Integer.valueOf(hVar.f331677e), 18202624, null);
        v0 v0Var = a0Var.f433709a;
        if (v0Var != null) {
            ((b) v0Var).a(d0Var, false);
        }
    }
}
