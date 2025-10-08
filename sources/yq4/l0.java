package yq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class l0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f438770d;

    /* renamed from: e */
    public int f438771e;

    /* renamed from: f */
    public int f438772f;

    /* renamed from: g */
    public e0 f438773g;

    /* renamed from: h */
    public f f438774h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) fVar;
        return oy0.f.a(Integer.valueOf(this.f438770d), Integer.valueOf(l0Var.f438770d)) && oy0.f.a(Integer.valueOf(this.f438771e), Integer.valueOf(l0Var.f438771e)) && oy0.f.a(Integer.valueOf(this.f438772f), Integer.valueOf(l0Var.f438772f)) && oy0.f.a(this.f438773g, l0Var.f438773g) && oy0.f.a(this.f438774h, l0Var.f438774h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f438770d);
            aVar.e(2, this.f438771e);
            aVar.e(3, this.f438772f);
            e0 e0Var = this.f438773g;
            if (e0Var != null) {
                aVar.i(4, e0Var.computeSize());
                this.f438773g.writeFields(aVar);
            }
            f fVar = this.f438774h;
            if (fVar != null) {
                aVar.i(5, fVar.computeSize());
                this.f438774h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f438770d) + 0 + gl5.a.e(2, this.f438771e) + gl5.a.e(3, this.f438772f);
            e0 e0Var2 = this.f438773g;
            if (e0Var2 != null) {
                iE += gl5.a.i(4, e0Var2.computeSize());
            }
            f fVar2 = this.f438774h;
            return fVar2 != null ? iE + gl5.a.i(5, fVar2.computeSize()) : iE;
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
        l0 l0Var = (l0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            l0Var.f438770d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            l0Var.f438771e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            l0Var.f438772f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                e0 e0Var3 = new e0();
                if (bArr != null && bArr.length > 0) {
                    e0Var3.parseFrom(bArr);
                }
                l0Var.f438773g = e0Var3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            f fVar3 = new f();
            if (bArr2 != null && bArr2.length > 0) {
                fVar3.parseFrom(bArr2);
            }
            l0Var.f438774h = fVar3;
        }
        return 0;
    }
}
