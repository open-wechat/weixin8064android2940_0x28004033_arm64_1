package yt2;

/* loaded from: classes8.dex */
public class f0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f439398d;

    /* renamed from: e, reason: collision with root package name */
    public String f439399e;

    /* renamed from: f, reason: collision with root package name */
    public int f439400f;

    /* renamed from: g, reason: collision with root package name */
    public int f439401g;

    /* renamed from: h, reason: collision with root package name */
    public String f439402h;

    /* renamed from: i, reason: collision with root package name */
    public int f439403i;

    /* renamed from: m, reason: collision with root package name */
    public String f439404m;

    /* renamed from: n, reason: collision with root package name */
    public String f439405n;

    /* renamed from: o, reason: collision with root package name */
    public String f439406o;

    /* renamed from: p, reason: collision with root package name */
    public String f439407p;

    /* renamed from: q, reason: collision with root package name */
    public String f439408q;

    /* renamed from: r, reason: collision with root package name */
    public String f439409r;

    /* renamed from: s, reason: collision with root package name */
    public String f439410s;

    /* renamed from: t, reason: collision with root package name */
    public String f439411t;

    /* renamed from: u, reason: collision with root package name */
    public String f439412u;

    /* renamed from: v, reason: collision with root package name */
    public String f439413v;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) fVar;
        return oy0.f.a(this.f439398d, f0Var.f439398d) && oy0.f.a(this.f439399e, f0Var.f439399e) && oy0.f.a(Integer.valueOf(this.f439400f), Integer.valueOf(f0Var.f439400f)) && oy0.f.a(Integer.valueOf(this.f439401g), Integer.valueOf(f0Var.f439401g)) && oy0.f.a(this.f439402h, f0Var.f439402h) && oy0.f.a(Integer.valueOf(this.f439403i), Integer.valueOf(f0Var.f439403i)) && oy0.f.a(this.f439404m, f0Var.f439404m) && oy0.f.a(this.f439405n, f0Var.f439405n) && oy0.f.a(this.f439406o, f0Var.f439406o) && oy0.f.a(this.f439407p, f0Var.f439407p) && oy0.f.a(this.f439408q, f0Var.f439408q) && oy0.f.a(this.f439409r, f0Var.f439409r) && oy0.f.a(this.f439410s, f0Var.f439410s) && oy0.f.a(this.f439411t, f0Var.f439411t) && oy0.f.a(this.f439412u, f0Var.f439412u) && oy0.f.a(this.f439413v, f0Var.f439413v);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f439398d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f439399e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f439400f);
            aVar.e(4, this.f439401g);
            String str3 = this.f439402h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f439403i);
            String str4 = this.f439404m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f439405n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            String str6 = this.f439406o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f439407p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            String str8 = this.f439408q;
            if (str8 != null) {
                aVar.j(11, str8);
            }
            String str9 = this.f439409r;
            if (str9 != null) {
                aVar.j(12, str9);
            }
            String str10 = this.f439410s;
            if (str10 != null) {
                aVar.j(13, str10);
            }
            String str11 = this.f439411t;
            if (str11 != null) {
                aVar.j(14, str11);
            }
            String str12 = this.f439412u;
            if (str12 != null) {
                aVar.j(15, str12);
            }
            String str13 = this.f439413v;
            if (str13 != null) {
                aVar.j(16, str13);
            }
            return 0;
        }
        if (i16 == 1) {
            String str14 = this.f439398d;
            int iJ = str14 != null ? gl5.a.j(1, str14) + 0 : 0;
            String str15 = this.f439399e;
            if (str15 != null) {
                iJ += gl5.a.j(2, str15);
            }
            int iE = iJ + gl5.a.e(3, this.f439400f) + gl5.a.e(4, this.f439401g);
            String str16 = this.f439402h;
            if (str16 != null) {
                iE += gl5.a.j(5, str16);
            }
            int iE2 = iE + gl5.a.e(6, this.f439403i);
            String str17 = this.f439404m;
            if (str17 != null) {
                iE2 += gl5.a.j(7, str17);
            }
            String str18 = this.f439405n;
            if (str18 != null) {
                iE2 += gl5.a.j(8, str18);
            }
            String str19 = this.f439406o;
            if (str19 != null) {
                iE2 += gl5.a.j(9, str19);
            }
            String str20 = this.f439407p;
            if (str20 != null) {
                iE2 += gl5.a.j(10, str20);
            }
            String str21 = this.f439408q;
            if (str21 != null) {
                iE2 += gl5.a.j(11, str21);
            }
            String str22 = this.f439409r;
            if (str22 != null) {
                iE2 += gl5.a.j(12, str22);
            }
            String str23 = this.f439410s;
            if (str23 != null) {
                iE2 += gl5.a.j(13, str23);
            }
            String str24 = this.f439411t;
            if (str24 != null) {
                iE2 += gl5.a.j(14, str24);
            }
            String str25 = this.f439412u;
            if (str25 != null) {
                iE2 += gl5.a.j(15, str25);
            }
            String str26 = this.f439413v;
            return str26 != null ? iE2 + gl5.a.j(16, str26) : iE2;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        f0 f0Var = (f0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                f0Var.f439398d = aVar3.k(iIntValue);
                return 0;
            case 2:
                f0Var.f439399e = aVar3.k(iIntValue);
                return 0;
            case 3:
                f0Var.f439400f = aVar3.g(iIntValue);
                return 0;
            case 4:
                f0Var.f439401g = aVar3.g(iIntValue);
                return 0;
            case 5:
                f0Var.f439402h = aVar3.k(iIntValue);
                return 0;
            case 6:
                f0Var.f439403i = aVar3.g(iIntValue);
                return 0;
            case 7:
                f0Var.f439404m = aVar3.k(iIntValue);
                return 0;
            case 8:
                f0Var.f439405n = aVar3.k(iIntValue);
                return 0;
            case 9:
                f0Var.f439406o = aVar3.k(iIntValue);
                return 0;
            case 10:
                f0Var.f439407p = aVar3.k(iIntValue);
                return 0;
            case 11:
                f0Var.f439408q = aVar3.k(iIntValue);
                return 0;
            case 12:
                f0Var.f439409r = aVar3.k(iIntValue);
                return 0;
            case 13:
                f0Var.f439410s = aVar3.k(iIntValue);
                return 0;
            case 14:
                f0Var.f439411t = aVar3.k(iIntValue);
                return 0;
            case 15:
                f0Var.f439412u = aVar3.k(iIntValue);
                return 0;
            case 16:
                f0Var.f439413v = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
