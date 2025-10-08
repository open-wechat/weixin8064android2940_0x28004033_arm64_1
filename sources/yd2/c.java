package yd2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.protocal.protobuf.FinderContact;
import sf2.j5;
import wq4.kg1;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes3.dex */
public abstract class c implements j5, i0 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f434883d;

    /* renamed from: e, reason: collision with root package name */
    public xa1 f434884e;

    /* renamed from: f, reason: collision with root package name */
    public int f434885f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f434886g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f434887h;

    public c(boolean z16, xa1 source) {
        kotlin.jvm.internal.o.g(source, "source");
        this.f434883d = z16;
        this.f434884e = source;
    }

    public String a() {
        kg1 kg1Var = (kg1) this.f434884e.getCustom(8);
        String string = kg1Var != null ? kg1Var.getString(1) : null;
        return string == null ? "" : string;
    }

    public String b() {
        FinderContact finderContact;
        th1 th1Var = (th1) this.f434884e.getCustom(13);
        String nickname = (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getNickname();
        return nickname == null ? "" : nickname;
    }

    public String c() {
        FinderContact finderContact;
        th1 th1Var = (th1) this.f434884e.getCustom(13);
        String username = (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getUsername();
        return username == null ? "" : username;
    }

    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (cVar.f434883d == this.f434883d && kotlin.jvm.internal.o.b(cVar.f434884e.getString(2), this.f434884e.getString(2)) && kotlin.jvm.internal.o.b(cVar.f434884e.getString(14), this.f434884e.getString(14))) {
                return 0;
            }
        }
        return -1;
    }

    public long e() {
        return this.f434884e.getLong(12);
    }

    public String f() {
        FinderContact finderContact;
        th1 th1Var = (th1) this.f434884e.getCustom(0);
        String username = (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getUsername();
        return username == null ? "" : username;
    }

    public String g() {
        return "msgType:" + this.f434884e.getInteger(1) + ", seq:" + this.f434884e.getLong(12) + ", likeCount:" + this.f434885f + ", selfLike:" + this.f434886g + ", fromUsername:" + c() + ", toUsername:" + f();
    }

    @Override // c75.c
    public long getItemId() {
        return this.f434884e.getLong(12);
    }

    @Override // c75.c
    public int h() {
        return this.f434884e.getInteger(1);
    }
}
