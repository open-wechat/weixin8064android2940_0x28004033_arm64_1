package zt2;

/* loaded from: classes9.dex */
public class f extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f447393d;

    /* renamed from: e, reason: collision with root package name */
    public String f447394e;

    /* renamed from: f, reason: collision with root package name */
    public String f447395f;

    /* renamed from: g, reason: collision with root package name */
    public String f447396g;

    /* renamed from: h, reason: collision with root package name */
    public int f447397h;

    /* renamed from: i, reason: collision with root package name */
    public int f447398i;

    /* renamed from: m, reason: collision with root package name */
    public int f447399m;

    /* renamed from: n, reason: collision with root package name */
    public int f447400n;

    /* renamed from: o, reason: collision with root package name */
    public String f447401o;

    /* renamed from: p, reason: collision with root package name */
    public String f447402p;

    /* renamed from: q, reason: collision with root package name */
    public String f447403q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f)) {
            return false;
        }
        f fVar2 = (f) fVar;
        return oy0.f.a(this.f447393d, fVar2.f447393d) && oy0.f.a(this.f447394e, fVar2.f447394e) && oy0.f.a(this.f447395f, fVar2.f447395f) && oy0.f.a(this.f447396g, fVar2.f447396g) && oy0.f.a(Integer.valueOf(this.f447397h), Integer.valueOf(fVar2.f447397h)) && oy0.f.a(Integer.valueOf(this.f447398i), Integer.valueOf(fVar2.f447398i)) && oy0.f.a(Integer.valueOf(this.f447399m), Integer.valueOf(fVar2.f447399m)) && oy0.f.a(Integer.valueOf(this.f447400n), Integer.valueOf(fVar2.f447400n)) && oy0.f.a(this.f447401o, fVar2.f447401o) && oy0.f.a(this.f447402p, fVar2.f447402p) && oy0.f.a(this.f447403q, fVar2.f447403q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f447393d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f447394e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f447395f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f447396g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f447397h);
            aVar.e(6, this.f447398i);
            aVar.e(7, this.f447399m);
            aVar.e(8, this.f447400n);
            String str5 = this.f447401o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f447402p;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            String str7 = this.f447403q;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f447393d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f447394e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f447395f;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f447396g;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            int iE = iJ + gl5.a.e(5, this.f447397h) + gl5.a.e(6, this.f447398i) + gl5.a.e(7, this.f447399m) + gl5.a.e(8, this.f447400n);
            String str12 = this.f447401o;
            if (str12 != null) {
                iE += gl5.a.j(9, str12);
            }
            String str13 = this.f447402p;
            if (str13 != null) {
                iE += gl5.a.j(10, str13);
            }
            String str14 = this.f447403q;
            return str14 != null ? iE + gl5.a.j(11, str14) : iE;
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
        f fVar = (f) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fVar.f447393d = aVar3.k(iIntValue);
                return 0;
            case 2:
                fVar.f447394e = aVar3.k(iIntValue);
                return 0;
            case 3:
                fVar.f447395f = aVar3.k(iIntValue);
                return 0;
            case 4:
                fVar.f447396g = aVar3.k(iIntValue);
                return 0;
            case 5:
                fVar.f447397h = aVar3.g(iIntValue);
                return 0;
            case 6:
                fVar.f447398i = aVar3.g(iIntValue);
                return 0;
            case 7:
                fVar.f447399m = aVar3.g(iIntValue);
                return 0;
            case 8:
                fVar.f447400n = aVar3.g(iIntValue);
                return 0;
            case 9:
                fVar.f447401o = aVar3.k(iIntValue);
                return 0;
            case 10:
                fVar.f447402p = aVar3.k(iIntValue);
                return 0;
            case 11:
                fVar.f447403q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
