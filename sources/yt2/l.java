package yt2;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class l extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public boolean f439440d;

    /* renamed from: e */
    public boolean f439441e;

    /* renamed from: f */
    public boolean f439442f;

    /* renamed from: g */
    public String f439443g;

    /* renamed from: h */
    public String f439444h;

    /* renamed from: i */
    public String f439445i;

    /* renamed from: m */
    public String f439446m;

    /* renamed from: n */
    public String f439447n;

    /* renamed from: o */
    public LinkedList f439448o = new LinkedList();

    /* renamed from: p */
    public long f439449p;

    /* renamed from: q */
    public long f439450q;

    /* renamed from: r */
    public long f439451r;

    /* renamed from: s */
    public String f439452s;

    /* renamed from: t */
    public String f439453t;

    /* renamed from: u */
    public int f439454u;

    /* renamed from: v */
    public String f439455v;

    /* renamed from: w */
    public String f439456w;

    /* renamed from: x */
    public String f439457x;

    /* renamed from: y */
    public String f439458y;

    /* renamed from: z */
    public g0 f439459z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l)) {
            return false;
        }
        l lVar = (l) fVar;
        return oy0.f.a(Boolean.valueOf(this.f439440d), Boolean.valueOf(lVar.f439440d)) && oy0.f.a(Boolean.valueOf(this.f439441e), Boolean.valueOf(lVar.f439441e)) && oy0.f.a(Boolean.valueOf(this.f439442f), Boolean.valueOf(lVar.f439442f)) && oy0.f.a(this.f439443g, lVar.f439443g) && oy0.f.a(this.f439444h, lVar.f439444h) && oy0.f.a(this.f439445i, lVar.f439445i) && oy0.f.a(this.f439446m, lVar.f439446m) && oy0.f.a(this.f439447n, lVar.f439447n) && oy0.f.a(this.f439448o, lVar.f439448o) && oy0.f.a(Long.valueOf(this.f439449p), Long.valueOf(lVar.f439449p)) && oy0.f.a(Long.valueOf(this.f439450q), Long.valueOf(lVar.f439450q)) && oy0.f.a(Long.valueOf(this.f439451r), Long.valueOf(lVar.f439451r)) && oy0.f.a(this.f439452s, lVar.f439452s) && oy0.f.a(this.f439453t, lVar.f439453t) && oy0.f.a(Integer.valueOf(this.f439454u), Integer.valueOf(lVar.f439454u)) && oy0.f.a(this.f439455v, lVar.f439455v) && oy0.f.a(this.f439456w, lVar.f439456w) && oy0.f.a(this.f439457x, lVar.f439457x) && oy0.f.a(this.f439458y, lVar.f439458y) && oy0.f.a(this.f439459z, lVar.f439459z);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f439440d);
            aVar.a(2, this.f439441e);
            aVar.a(3, this.f439442f);
            String str = this.f439443g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f439444h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f439445i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f439446m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f439447n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            aVar.g(9, 8, this.f439448o);
            aVar.h(10, this.f439449p);
            aVar.h(11, this.f439450q);
            aVar.h(12, this.f439451r);
            String str6 = this.f439452s;
            if (str6 != null) {
                aVar.j(13, str6);
            }
            String str7 = this.f439453t;
            if (str7 != null) {
                aVar.j(14, str7);
            }
            aVar.e(15, this.f439454u);
            String str8 = this.f439455v;
            if (str8 != null) {
                aVar.j(16, str8);
            }
            String str9 = this.f439456w;
            if (str9 != null) {
                aVar.j(17, str9);
            }
            String str10 = this.f439457x;
            if (str10 != null) {
                aVar.j(18, str10);
            }
            String str11 = this.f439458y;
            if (str11 != null) {
                aVar.j(19, str11);
            }
            g0 g0Var = this.f439459z;
            if (g0Var != null) {
                aVar.i(20, g0Var.computeSize());
                this.f439459z.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f439440d) + 0 + gl5.a.a(2, this.f439441e) + gl5.a.a(3, this.f439442f);
            String str12 = this.f439443g;
            if (str12 != null) {
                iA += gl5.a.j(4, str12);
            }
            String str13 = this.f439444h;
            if (str13 != null) {
                iA += gl5.a.j(5, str13);
            }
            String str14 = this.f439445i;
            if (str14 != null) {
                iA += gl5.a.j(6, str14);
            }
            String str15 = this.f439446m;
            if (str15 != null) {
                iA += gl5.a.j(7, str15);
            }
            String str16 = this.f439447n;
            if (str16 != null) {
                iA += gl5.a.j(8, str16);
            }
            int iG = iA + gl5.a.g(9, 8, this.f439448o) + gl5.a.h(10, this.f439449p) + gl5.a.h(11, this.f439450q) + gl5.a.h(12, this.f439451r);
            String str17 = this.f439452s;
            if (str17 != null) {
                iG += gl5.a.j(13, str17);
            }
            String str18 = this.f439453t;
            if (str18 != null) {
                iG += gl5.a.j(14, str18);
            }
            int iE = iG + gl5.a.e(15, this.f439454u);
            String str19 = this.f439455v;
            if (str19 != null) {
                iE += gl5.a.j(16, str19);
            }
            String str20 = this.f439456w;
            if (str20 != null) {
                iE += gl5.a.j(17, str20);
            }
            String str21 = this.f439457x;
            if (str21 != null) {
                iE += gl5.a.j(18, str21);
            }
            String str22 = this.f439458y;
            if (str22 != null) {
                iE += gl5.a.j(19, str22);
            }
            g0 g0Var2 = this.f439459z;
            return g0Var2 != null ? iE + gl5.a.i(20, g0Var2.computeSize()) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f439448o.clear();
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
        l lVar = (l) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lVar.f439440d = aVar3.c(iIntValue);
                return 0;
            case 2:
                lVar.f439441e = aVar3.c(iIntValue);
                return 0;
            case 3:
                lVar.f439442f = aVar3.c(iIntValue);
                return 0;
            case 4:
                lVar.f439443g = aVar3.k(iIntValue);
                return 0;
            case 5:
                lVar.f439444h = aVar3.k(iIntValue);
                return 0;
            case 6:
                lVar.f439445i = aVar3.k(iIntValue);
                return 0;
            case 7:
                lVar.f439446m = aVar3.k(iIntValue);
                return 0;
            case 8:
                lVar.f439447n = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    c0 c0Var = new c0();
                    if (bArr2 != null && bArr2.length > 0) {
                        c0Var.parseFrom(bArr2);
                    }
                    lVar.f439448o.add(c0Var);
                }
                return 0;
            case 10:
                lVar.f439449p = aVar3.i(iIntValue);
                return 0;
            case 11:
                lVar.f439450q = aVar3.i(iIntValue);
                return 0;
            case 12:
                lVar.f439451r = aVar3.i(iIntValue);
                return 0;
            case 13:
                lVar.f439452s = aVar3.k(iIntValue);
                return 0;
            case 14:
                lVar.f439453t = aVar3.k(iIntValue);
                return 0;
            case 15:
                lVar.f439454u = aVar3.g(iIntValue);
                return 0;
            case 16:
                lVar.f439455v = aVar3.k(iIntValue);
                return 0;
            case 17:
                lVar.f439456w = aVar3.k(iIntValue);
                return 0;
            case 18:
                lVar.f439457x = aVar3.k(iIntValue);
                return 0;
            case 19:
                lVar.f439458y = aVar3.k(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    g0 g0Var3 = new g0();
                    if (bArr3 != null && bArr3.length > 0) {
                        g0Var3.parseFrom(bArr3);
                    }
                    lVar.f439459z = g0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
