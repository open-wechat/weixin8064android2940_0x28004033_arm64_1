package yq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class n0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f438784d;

    /* renamed from: e */
    public f0 f438785e;

    /* renamed from: f */
    public g f438786f;

    /* renamed from: g */
    public int f438787g;

    /* renamed from: h */
    public boolean f438788h;

    /* renamed from: i */
    public String f438789i;

    /* renamed from: m */
    public e1 f438790m;

    /* renamed from: n */
    public o0 f438791n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) fVar;
        return oy0.f.a(Integer.valueOf(this.f438784d), Integer.valueOf(n0Var.f438784d)) && oy0.f.a(this.f438785e, n0Var.f438785e) && oy0.f.a(this.f438786f, n0Var.f438786f) && oy0.f.a(Integer.valueOf(this.f438787g), Integer.valueOf(n0Var.f438787g)) && oy0.f.a(Boolean.valueOf(this.f438788h), Boolean.valueOf(n0Var.f438788h)) && oy0.f.a(this.f438789i, n0Var.f438789i) && oy0.f.a(this.f438790m, n0Var.f438790m) && oy0.f.a(this.f438791n, n0Var.f438791n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f438784d);
            f0 f0Var = this.f438785e;
            if (f0Var != null) {
                aVar.i(2, f0Var.computeSize());
                this.f438785e.writeFields(aVar);
            }
            g gVar = this.f438786f;
            if (gVar != null) {
                aVar.i(3, gVar.computeSize());
                this.f438786f.writeFields(aVar);
            }
            aVar.e(4, this.f438787g);
            aVar.a(5, this.f438788h);
            String str = this.f438789i;
            if (str != null) {
                aVar.j(6, str);
            }
            e1 e1Var = this.f438790m;
            if (e1Var != null) {
                aVar.i(7, e1Var.computeSize());
                this.f438790m.writeFields(aVar);
            }
            o0 o0Var = this.f438791n;
            if (o0Var != null) {
                aVar.i(8, o0Var.computeSize());
                this.f438791n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f438784d) + 0;
            f0 f0Var2 = this.f438785e;
            if (f0Var2 != null) {
                iE += gl5.a.i(2, f0Var2.computeSize());
            }
            g gVar2 = this.f438786f;
            if (gVar2 != null) {
                iE += gl5.a.i(3, gVar2.computeSize());
            }
            int iE2 = iE + gl5.a.e(4, this.f438787g) + gl5.a.a(5, this.f438788h);
            String str2 = this.f438789i;
            if (str2 != null) {
                iE2 += gl5.a.j(6, str2);
            }
            e1 e1Var2 = this.f438790m;
            if (e1Var2 != null) {
                iE2 += gl5.a.i(7, e1Var2.computeSize());
            }
            o0 o0Var2 = this.f438791n;
            return o0Var2 != null ? iE2 + gl5.a.i(8, o0Var2.computeSize()) : iE2;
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
        n0 n0Var = (n0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                n0Var.f438784d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    f0 f0Var3 = new f0();
                    if (bArr != null && bArr.length > 0) {
                        f0Var3.parseFrom(bArr);
                    }
                    n0Var.f438785e = f0Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    g gVar3 = new g();
                    if (bArr2 != null && bArr2.length > 0) {
                        gVar3.parseFrom(bArr2);
                    }
                    n0Var.f438786f = gVar3;
                }
                return 0;
            case 4:
                n0Var.f438787g = aVar3.g(iIntValue);
                return 0;
            case 5:
                n0Var.f438788h = aVar3.c(iIntValue);
                return 0;
            case 6:
                n0Var.f438789i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    e1 e1Var3 = new e1();
                    if (bArr3 != null && bArr3.length > 0) {
                        e1Var3.parseFrom(bArr3);
                    }
                    n0Var.f438790m = e1Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    o0 o0Var3 = new o0();
                    if (bArr4 != null && bArr4.length > 0) {
                        o0Var3.parseFrom(bArr4);
                    }
                    n0Var.f438791n = o0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
