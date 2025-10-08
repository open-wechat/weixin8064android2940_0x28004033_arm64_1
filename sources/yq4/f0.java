package yq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class f0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public e0 f438720d;

    /* renamed from: e */
    public String f438721e;

    /* renamed from: f */
    public final LinkedList f438722f = new LinkedList();

    /* renamed from: g */
    public String f438723g;

    /* renamed from: h */
    public String f438724h;

    /* renamed from: i */
    public long f438725i;

    /* renamed from: m */
    public g0 f438726m;

    /* renamed from: n */
    public int f438727n;

    /* renamed from: o */
    public long f438728o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) fVar;
        return oy0.f.a(this.f438720d, f0Var.f438720d) && oy0.f.a(this.f438721e, f0Var.f438721e) && oy0.f.a(this.f438722f, f0Var.f438722f) && oy0.f.a(this.f438723g, f0Var.f438723g) && oy0.f.a(this.f438724h, f0Var.f438724h) && oy0.f.a(Long.valueOf(this.f438725i), Long.valueOf(f0Var.f438725i)) && oy0.f.a(this.f438726m, f0Var.f438726m) && oy0.f.a(Integer.valueOf(this.f438727n), Integer.valueOf(f0Var.f438727n)) && oy0.f.a(Long.valueOf(this.f438728o), Long.valueOf(f0Var.f438728o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f438722f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            e0 e0Var = this.f438720d;
            if (e0Var != null) {
                aVar.i(1, e0Var.computeSize());
                this.f438720d.writeFields(aVar);
            }
            String str = this.f438721e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, linkedList);
            String str2 = this.f438723g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f438724h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.h(6, this.f438725i);
            g0 g0Var = this.f438726m;
            if (g0Var != null) {
                aVar.i(7, g0Var.computeSize());
                this.f438726m.writeFields(aVar);
            }
            aVar.e(8, this.f438727n);
            aVar.h(9, this.f438728o);
            return 0;
        }
        if (i16 == 1) {
            e0 e0Var2 = this.f438720d;
            int i17 = e0Var2 != null ? 0 + gl5.a.i(1, e0Var2.computeSize()) : 0;
            String str4 = this.f438721e;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iG = i17 + gl5.a.g(3, 1, linkedList);
            String str5 = this.f438723g;
            if (str5 != null) {
                iG += gl5.a.j(4, str5);
            }
            String str6 = this.f438724h;
            if (str6 != null) {
                iG += gl5.a.j(5, str6);
            }
            int iH = iG + gl5.a.h(6, this.f438725i);
            g0 g0Var2 = this.f438726m;
            if (g0Var2 != null) {
                iH += gl5.a.i(7, g0Var2.computeSize());
            }
            return iH + gl5.a.e(8, this.f438727n) + gl5.a.h(9, this.f438728o);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        f0 f0Var = (f0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    e0 e0Var3 = new e0();
                    if (bArr2 != null && bArr2.length > 0) {
                        e0Var3.parseFrom(bArr2);
                    }
                    f0Var.f438720d = e0Var3;
                }
                return 0;
            case 2:
                f0Var.f438721e = aVar3.k(iIntValue);
                return 0;
            case 3:
                f0Var.f438722f.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                f0Var.f438723g = aVar3.k(iIntValue);
                return 0;
            case 5:
                f0Var.f438724h = aVar3.k(iIntValue);
                return 0;
            case 6:
                f0Var.f438725i = aVar3.i(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    g0 g0Var3 = new g0();
                    if (bArr3 != null && bArr3.length > 0) {
                        g0Var3.parseFrom(bArr3);
                    }
                    f0Var.f438726m = g0Var3;
                }
                return 0;
            case 8:
                f0Var.f438727n = aVar3.g(iIntValue);
                return 0;
            case 9:
                f0Var.f438728o = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
