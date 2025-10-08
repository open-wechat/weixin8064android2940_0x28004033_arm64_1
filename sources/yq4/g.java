package yq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class g extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public f f438729d;

    /* renamed from: e */
    public h f438730e;

    /* renamed from: f */
    public String f438731f;

    /* renamed from: g */
    public String f438732g;

    /* renamed from: h */
    public String f438733h;

    /* renamed from: i */
    public m0 f438734i;

    /* renamed from: m */
    public int f438735m;

    /* renamed from: n */
    public String f438736n;

    /* renamed from: o */
    public long f438737o;

    /* renamed from: p */
    public String f438738p;

    /* renamed from: q */
    public int f438739q;

    /* renamed from: r */
    public String f438740r;

    /* renamed from: s */
    public long f438741s;

    /* renamed from: t */
    public String f438742t;

    /* renamed from: u */
    public int f438743u;

    /* renamed from: v */
    public p0 f438744v;

    /* renamed from: w */
    public h0 f438745w;

    /* renamed from: x */
    public com.tencent.mm.protobuf.g f438746x;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g)) {
            return false;
        }
        g gVar = (g) fVar;
        return oy0.f.a(this.f438729d, gVar.f438729d) && oy0.f.a(this.f438730e, gVar.f438730e) && oy0.f.a(this.f438731f, gVar.f438731f) && oy0.f.a(this.f438732g, gVar.f438732g) && oy0.f.a(this.f438733h, gVar.f438733h) && oy0.f.a(this.f438734i, gVar.f438734i) && oy0.f.a(Integer.valueOf(this.f438735m), Integer.valueOf(gVar.f438735m)) && oy0.f.a(this.f438736n, gVar.f438736n) && oy0.f.a(Long.valueOf(this.f438737o), Long.valueOf(gVar.f438737o)) && oy0.f.a(this.f438738p, gVar.f438738p) && oy0.f.a(Integer.valueOf(this.f438739q), Integer.valueOf(gVar.f438739q)) && oy0.f.a(this.f438740r, gVar.f438740r) && oy0.f.a(Long.valueOf(this.f438741s), Long.valueOf(gVar.f438741s)) && oy0.f.a(this.f438742t, gVar.f438742t) && oy0.f.a(Integer.valueOf(this.f438743u), Integer.valueOf(gVar.f438743u)) && oy0.f.a(this.f438744v, gVar.f438744v) && oy0.f.a(this.f438745w, gVar.f438745w) && oy0.f.a(this.f438746x, gVar.f438746x);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            f fVar = this.f438729d;
            if (fVar != null) {
                aVar.i(1, fVar.computeSize());
                this.f438729d.writeFields(aVar);
            }
            h hVar = this.f438730e;
            if (hVar != null) {
                aVar.i(2, hVar.computeSize());
                this.f438730e.writeFields(aVar);
            }
            String str = this.f438731f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f438732g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f438733h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            m0 m0Var = this.f438734i;
            if (m0Var != null) {
                aVar.i(6, m0Var.computeSize());
                this.f438734i.writeFields(aVar);
            }
            aVar.e(7, this.f438735m);
            String str4 = this.f438736n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.h(9, this.f438737o);
            String str5 = this.f438738p;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            aVar.e(11, this.f438739q);
            String str6 = this.f438740r;
            if (str6 != null) {
                aVar.j(12, str6);
            }
            aVar.h(13, this.f438741s);
            String str7 = this.f438742t;
            if (str7 != null) {
                aVar.j(14, str7);
            }
            aVar.e(15, this.f438743u);
            p0 p0Var = this.f438744v;
            if (p0Var != null) {
                aVar.i(16, p0Var.computeSize());
                this.f438744v.writeFields(aVar);
            }
            h0 h0Var = this.f438745w;
            if (h0Var != null) {
                aVar.i(17, h0Var.computeSize());
                this.f438745w.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f438746x;
            if (gVar != null) {
                aVar.b(18, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            f fVar2 = this.f438729d;
            int i17 = fVar2 != null ? gl5.a.i(1, fVar2.computeSize()) + 0 : 0;
            h hVar2 = this.f438730e;
            if (hVar2 != null) {
                i17 += gl5.a.i(2, hVar2.computeSize());
            }
            String str8 = this.f438731f;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            String str9 = this.f438732g;
            if (str9 != null) {
                i17 += gl5.a.j(4, str9);
            }
            String str10 = this.f438733h;
            if (str10 != null) {
                i17 += gl5.a.j(5, str10);
            }
            m0 m0Var2 = this.f438734i;
            if (m0Var2 != null) {
                i17 += gl5.a.i(6, m0Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(7, this.f438735m);
            String str11 = this.f438736n;
            if (str11 != null) {
                iE += gl5.a.j(8, str11);
            }
            int iH = iE + gl5.a.h(9, this.f438737o);
            String str12 = this.f438738p;
            if (str12 != null) {
                iH += gl5.a.j(10, str12);
            }
            int iE2 = iH + gl5.a.e(11, this.f438739q);
            String str13 = this.f438740r;
            if (str13 != null) {
                iE2 += gl5.a.j(12, str13);
            }
            int iH2 = iE2 + gl5.a.h(13, this.f438741s);
            String str14 = this.f438742t;
            if (str14 != null) {
                iH2 += gl5.a.j(14, str14);
            }
            int iE3 = iH2 + gl5.a.e(15, this.f438743u);
            p0 p0Var2 = this.f438744v;
            if (p0Var2 != null) {
                iE3 += gl5.a.i(16, p0Var2.computeSize());
            }
            h0 h0Var2 = this.f438745w;
            if (h0Var2 != null) {
                iE3 += gl5.a.i(17, h0Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar2 = this.f438746x;
            return gVar2 != null ? iE3 + gl5.a.b(18, gVar2) : iE3;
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
        g gVar3 = (g) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    f fVar3 = new f();
                    if (bArr != null && bArr.length > 0) {
                        fVar3.parseFrom(bArr);
                    }
                    gVar3.f438729d = fVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    h hVar3 = new h();
                    if (bArr2 != null && bArr2.length > 0) {
                        hVar3.parseFrom(bArr2);
                    }
                    gVar3.f438730e = hVar3;
                }
                return 0;
            case 3:
                gVar3.f438731f = aVar3.k(iIntValue);
                return 0;
            case 4:
                gVar3.f438732g = aVar3.k(iIntValue);
                return 0;
            case 5:
                gVar3.f438733h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    m0 m0Var3 = new m0();
                    if (bArr3 != null && bArr3.length > 0) {
                        m0Var3.parseFrom(bArr3);
                    }
                    gVar3.f438734i = m0Var3;
                }
                return 0;
            case 7:
                gVar3.f438735m = aVar3.g(iIntValue);
                return 0;
            case 8:
                gVar3.f438736n = aVar3.k(iIntValue);
                return 0;
            case 9:
                gVar3.f438737o = aVar3.i(iIntValue);
                return 0;
            case 10:
                gVar3.f438738p = aVar3.k(iIntValue);
                return 0;
            case 11:
                gVar3.f438739q = aVar3.g(iIntValue);
                return 0;
            case 12:
                gVar3.f438740r = aVar3.k(iIntValue);
                return 0;
            case 13:
                gVar3.f438741s = aVar3.i(iIntValue);
                return 0;
            case 14:
                gVar3.f438742t = aVar3.k(iIntValue);
                return 0;
            case 15:
                gVar3.f438743u = aVar3.g(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    p0 p0Var3 = new p0();
                    if (bArr4 != null && bArr4.length > 0) {
                        p0Var3.parseFrom(bArr4);
                    }
                    gVar3.f438744v = p0Var3;
                }
                return 0;
            case 17:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    h0 h0Var3 = new h0();
                    if (bArr5 != null && bArr5.length > 0) {
                        h0Var3.parseFrom(bArr5);
                    }
                    gVar3.f438745w = h0Var3;
                }
                return 0;
            case 18:
                gVar3.f438746x = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
