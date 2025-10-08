package yt2;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class e0 extends com.tencent.mm.protobuf.f {
    public boolean B;
    public g0 C;

    /* renamed from: d, reason: collision with root package name */
    public String f439375d;

    /* renamed from: e, reason: collision with root package name */
    public long f439376e;

    /* renamed from: f, reason: collision with root package name */
    public k f439377f;

    /* renamed from: g, reason: collision with root package name */
    public f0 f439378g;

    /* renamed from: i, reason: collision with root package name */
    public j f439380i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f439381m;

    /* renamed from: n, reason: collision with root package name */
    public d0 f439382n;

    /* renamed from: p, reason: collision with root package name */
    public int f439384p;

    /* renamed from: q, reason: collision with root package name */
    public String f439385q;

    /* renamed from: r, reason: collision with root package name */
    public int f439386r;

    /* renamed from: s, reason: collision with root package name */
    public String f439387s;

    /* renamed from: t, reason: collision with root package name */
    public v f439388t;

    /* renamed from: v, reason: collision with root package name */
    public boolean f439390v;

    /* renamed from: w, reason: collision with root package name */
    public int f439391w;

    /* renamed from: x, reason: collision with root package name */
    public e f439392x;

    /* renamed from: y, reason: collision with root package name */
    public t f439393y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f439394z;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f439379h = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f439383o = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public final LinkedList f439389u = new LinkedList();
    public boolean A = false;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) fVar;
        return oy0.f.a(this.f439375d, e0Var.f439375d) && oy0.f.a(Long.valueOf(this.f439376e), Long.valueOf(e0Var.f439376e)) && oy0.f.a(this.f439377f, e0Var.f439377f) && oy0.f.a(this.f439378g, e0Var.f439378g) && oy0.f.a(this.f439379h, e0Var.f439379h) && oy0.f.a(this.f439380i, e0Var.f439380i) && oy0.f.a(Boolean.valueOf(this.f439381m), Boolean.valueOf(e0Var.f439381m)) && oy0.f.a(this.f439382n, e0Var.f439382n) && oy0.f.a(this.f439383o, e0Var.f439383o) && oy0.f.a(Integer.valueOf(this.f439384p), Integer.valueOf(e0Var.f439384p)) && oy0.f.a(this.f439385q, e0Var.f439385q) && oy0.f.a(Integer.valueOf(this.f439386r), Integer.valueOf(e0Var.f439386r)) && oy0.f.a(this.f439387s, e0Var.f439387s) && oy0.f.a(this.f439388t, e0Var.f439388t) && oy0.f.a(this.f439389u, e0Var.f439389u) && oy0.f.a(Boolean.valueOf(this.f439390v), Boolean.valueOf(e0Var.f439390v)) && oy0.f.a(Integer.valueOf(this.f439391w), Integer.valueOf(e0Var.f439391w)) && oy0.f.a(this.f439392x, e0Var.f439392x) && oy0.f.a(this.f439393y, e0Var.f439393y) && oy0.f.a(Boolean.valueOf(this.f439394z), Boolean.valueOf(e0Var.f439394z)) && oy0.f.a(Boolean.valueOf(this.A), Boolean.valueOf(e0Var.A)) && oy0.f.a(Boolean.valueOf(this.B), Boolean.valueOf(e0Var.B)) && oy0.f.a(this.C, e0Var.C);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f439389u;
        LinkedList linkedList2 = this.f439383o;
        LinkedList linkedList3 = this.f439379h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f439375d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f439376e);
            k kVar = this.f439377f;
            if (kVar != null) {
                aVar.i(3, kVar.computeSize());
                this.f439377f.writeFields(aVar);
            }
            f0 f0Var = this.f439378g;
            if (f0Var != null) {
                aVar.i(4, f0Var.computeSize());
                this.f439378g.writeFields(aVar);
            }
            aVar.g(5, 8, linkedList3);
            j jVar = this.f439380i;
            if (jVar != null) {
                aVar.i(6, jVar.computeSize());
                this.f439380i.writeFields(aVar);
            }
            aVar.a(7, this.f439381m);
            d0 d0Var = this.f439382n;
            if (d0Var != null) {
                aVar.i(8, d0Var.computeSize());
                this.f439382n.writeFields(aVar);
            }
            aVar.g(9, 8, linkedList2);
            aVar.e(10, this.f439384p);
            String str2 = this.f439385q;
            if (str2 != null) {
                aVar.j(11, str2);
            }
            aVar.e(12, this.f439386r);
            String str3 = this.f439387s;
            if (str3 != null) {
                aVar.j(13, str3);
            }
            v vVar = this.f439388t;
            if (vVar != null) {
                aVar.i(14, vVar.computeSize());
                this.f439388t.writeFields(aVar);
            }
            aVar.g(15, 1, linkedList);
            aVar.a(16, this.f439390v);
            aVar.e(17, this.f439391w);
            e eVar = this.f439392x;
            if (eVar != null) {
                aVar.i(18, eVar.computeSize());
                this.f439392x.writeFields(aVar);
            }
            t tVar = this.f439393y;
            if (tVar != null) {
                aVar.i(19, tVar.computeSize());
                this.f439393y.writeFields(aVar);
            }
            aVar.a(20, this.f439394z);
            aVar.a(21, this.A);
            aVar.a(22, this.B);
            g0 g0Var = this.C;
            if (g0Var != null) {
                aVar.i(23, g0Var.computeSize());
                this.C.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f439375d;
            int iJ = (str4 != null ? gl5.a.j(1, str4) + 0 : 0) + gl5.a.h(2, this.f439376e);
            k kVar2 = this.f439377f;
            if (kVar2 != null) {
                iJ += gl5.a.i(3, kVar2.computeSize());
            }
            f0 f0Var2 = this.f439378g;
            if (f0Var2 != null) {
                iJ += gl5.a.i(4, f0Var2.computeSize());
            }
            int iG = iJ + gl5.a.g(5, 8, linkedList3);
            j jVar2 = this.f439380i;
            if (jVar2 != null) {
                iG += gl5.a.i(6, jVar2.computeSize());
            }
            int iA = iG + gl5.a.a(7, this.f439381m);
            d0 d0Var2 = this.f439382n;
            if (d0Var2 != null) {
                iA += gl5.a.i(8, d0Var2.computeSize());
            }
            int iG2 = iA + gl5.a.g(9, 8, linkedList2) + gl5.a.e(10, this.f439384p);
            String str5 = this.f439385q;
            if (str5 != null) {
                iG2 += gl5.a.j(11, str5);
            }
            int iE = iG2 + gl5.a.e(12, this.f439386r);
            String str6 = this.f439387s;
            if (str6 != null) {
                iE += gl5.a.j(13, str6);
            }
            v vVar2 = this.f439388t;
            if (vVar2 != null) {
                iE += gl5.a.i(14, vVar2.computeSize());
            }
            int iG3 = iE + gl5.a.g(15, 1, linkedList) + gl5.a.a(16, this.f439390v) + gl5.a.e(17, this.f439391w);
            e eVar2 = this.f439392x;
            if (eVar2 != null) {
                iG3 += gl5.a.i(18, eVar2.computeSize());
            }
            t tVar2 = this.f439393y;
            if (tVar2 != null) {
                iG3 += gl5.a.i(19, tVar2.computeSize());
            }
            int iA2 = iG3 + gl5.a.a(20, this.f439394z) + gl5.a.a(21, this.A) + gl5.a.a(22, this.B);
            g0 g0Var2 = this.C;
            return g0Var2 != null ? iA2 + gl5.a.i(23, g0Var2.computeSize()) : iA2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        e0 e0Var = (e0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                e0Var.f439375d = aVar3.k(iIntValue);
                return 0;
            case 2:
                e0Var.f439376e = aVar3.i(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    k kVar3 = new k();
                    if (bArr2 != null && bArr2.length > 0) {
                        kVar3.parseFrom(bArr2);
                    }
                    e0Var.f439377f = kVar3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    f0 f0Var3 = new f0();
                    if (bArr3 != null && bArr3.length > 0) {
                        f0Var3.parseFrom(bArr3);
                    }
                    e0Var.f439378g = f0Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    c0 c0Var = new c0();
                    if (bArr4 != null && bArr4.length > 0) {
                        c0Var.parseFrom(bArr4);
                    }
                    e0Var.f439379h.add(c0Var);
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    j jVar3 = new j();
                    if (bArr5 != null && bArr5.length > 0) {
                        jVar3.parseFrom(bArr5);
                    }
                    e0Var.f439380i = jVar3;
                }
                return 0;
            case 7:
                e0Var.f439381m = aVar3.c(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    d0 d0Var3 = new d0();
                    if (bArr6 != null && bArr6.length > 0) {
                        d0Var3.parseFrom(bArr6);
                    }
                    e0Var.f439382n = d0Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    d0 d0Var4 = new d0();
                    if (bArr7 != null && bArr7.length > 0) {
                        d0Var4.parseFrom(bArr7);
                    }
                    e0Var.f439383o.add(d0Var4);
                }
                return 0;
            case 10:
                e0Var.f439384p = aVar3.g(iIntValue);
                return 0;
            case 11:
                e0Var.f439385q = aVar3.k(iIntValue);
                return 0;
            case 12:
                e0Var.f439386r = aVar3.g(iIntValue);
                return 0;
            case 13:
                e0Var.f439387s = aVar3.k(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    v vVar3 = new v();
                    if (bArr8 != null && bArr8.length > 0) {
                        vVar3.parseFrom(bArr8);
                    }
                    e0Var.f439388t = vVar3;
                }
                return 0;
            case 15:
                e0Var.f439389u.add(aVar3.k(iIntValue));
                return 0;
            case 16:
                e0Var.f439390v = aVar3.c(iIntValue);
                return 0;
            case 17:
                e0Var.f439391w = aVar3.g(iIntValue);
                return 0;
            case 18:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i36 = 0; i36 < size8; i36++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i36);
                    e eVar3 = new e();
                    if (bArr9 != null && bArr9.length > 0) {
                        eVar3.parseFrom(bArr9);
                    }
                    e0Var.f439392x = eVar3;
                }
                return 0;
            case 19:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i37 = 0; i37 < size9; i37++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i37);
                    t tVar3 = new t();
                    if (bArr10 != null && bArr10.length > 0) {
                        tVar3.parseFrom(bArr10);
                    }
                    e0Var.f439393y = tVar3;
                }
                return 0;
            case 20:
                e0Var.f439394z = aVar3.c(iIntValue);
                return 0;
            case 21:
                e0Var.A = aVar3.c(iIntValue);
                return 0;
            case 22:
                e0Var.B = aVar3.c(iIntValue);
                return 0;
            case 23:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i38 = 0; i38 < size10; i38++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i38);
                    g0 g0Var3 = new g0();
                    if (bArr11 != null && bArr11.length > 0) {
                        g0Var3.parseFrom(bArr11);
                    }
                    e0Var.C = g0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
