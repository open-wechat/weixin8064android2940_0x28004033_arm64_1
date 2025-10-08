package yp;

import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.w5;
import com.tencent.mm.feature.emoji.m0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.List;
import rg0.j1;

/* loaded from: classes10.dex */
public abstract class r {

    /* renamed from: a */
    public final IEmojiInfo f438266a;

    /* renamed from: b */
    public zp.f f438267b;

    public r(IEmojiInfo emojiInfo) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        this.f438266a = emojiInfo;
    }

    public static /* synthetic */ void e(r rVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reload");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        rVar.d(z16);
    }

    public static /* synthetic */ void g(r rVar, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
        }
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        rVar.f(z16);
    }

    public void a() {
        zp.f fVar = this.f438267b;
        if (fVar != null) {
            fVar.g(this);
        }
    }

    public zp.f b() {
        ((m0) ((w5) n0.c(w5.class))).getClass();
        IEmojiInfo emojiInfo = this.f438266a;
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        up.h hVar = up.h.f374649a;
        EmojiInfo emojiInfo2 = (EmojiInfo) emojiInfo;
        zp.f fVar = (zp.f) up.h.f374650b.get(emojiInfo2.getMd5());
        return fVar == null ? ((vg0.c) j1.p().a()).a() ? new zp.d(emojiInfo2) : new zp.j(emojiInfo2) : fVar;
    }

    public abstract void c(boolean z16);

    public void d(boolean z16) {
        zp.f fVar = this.f438267b;
        if (fVar != null) {
            fVar.g(this);
        }
        zp.f fVarB = b();
        this.f438267b = fVarB;
        if (fVarB != null) {
            if (fVarB.f446535n) {
                c(fVarB.f446534m);
            } else {
                List list = fVarB.f446536o;
                if (!list.contains(this)) {
                    list.add(this);
                }
            }
        }
        zp.f fVar2 = this.f438267b;
        if (fVar2 == null || fVar2.f446531g) {
            return;
        }
        fVar2.f446531g = true;
        w5 w5Var = (w5) n0.c(w5.class);
        String key = fVar2.e();
        ((m0) w5Var).getClass();
        kotlin.jvm.internal.o.g(key, "key");
        up.h hVar = up.h.f374649a;
        m2.j("MicroMsg.EmojiLoader", "addTask: " + key + ' ' + z16, null);
        up.h.f374650b.put(key, fVar2);
        if (z16) {
            up.h.f374651c.a(fVar2);
        } else {
            fVar2.run();
        }
    }

    public abstract void f(boolean z16);
}
