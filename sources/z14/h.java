package z14;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import wq4.x16;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a */
    public final int f441075a;

    /* renamed from: b */
    public final long f441076b;

    /* renamed from: c */
    public final int f441077c;

    /* renamed from: d */
    public final String f441078d;

    /* renamed from: e */
    public final i f441079e;

    /* renamed from: f */
    public x16 f441080f;

    /* renamed from: g */
    public final String f441081g;

    public h(int i16, long j16, int i17, String username) {
        o.g(username, "username");
        this.f441075a = i16;
        this.f441076b = j16;
        this.f441077c = i17;
        this.f441078d = username;
        this.f441079e = i.f441084f;
        x16 x16Var = new x16();
        x16Var.f413919f = "";
        x16Var.f413921h = "";
        x16Var.f413917d = "";
        this.f441080f = x16Var;
        this.f441081g = "";
    }

    public final boolean a() {
        return this.f441079e == i.f441083e;
    }

    public final boolean b() {
        a();
        m2.j("MicroMsg.Story.StoryVideoItem", "item" + this.f441081g + " is not fake isVLogFakeVideo", null);
        return false;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        i iVar = i.f441082d;
        i iVar2 = this.f441079e;
        if (iVar2 == iVar && ((h) obj).f441079e == iVar) {
            return true;
        }
        if (a()) {
            h hVar = (h) obj;
            if (hVar.a() && x8.D0(this.f441081g, hVar.f441081g)) {
                return true;
            }
        }
        i iVar3 = i.f441084f;
        if (iVar2 == iVar3) {
            h hVar2 = (h) obj;
            hVar2.getClass();
            if ((hVar2.f441079e == iVar3) && this.f441075a == hVar2.f441075a) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public String toString() {
        return "[VideoItem=" + super.hashCode() + ",localId=:" + this.f441075a + ",storyId=" + this.f441076b + ",videoType:=" + this.f441079e + ", username=" + this.f441078d + ", url=" + this.f441080f.f413919f + ']';
    }
}
