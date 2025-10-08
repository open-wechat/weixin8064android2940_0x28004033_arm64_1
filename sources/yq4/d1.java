package yq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class d1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f438710d;

    /* renamed from: e, reason: collision with root package name */
    public e0 f438711e;

    /* renamed from: f, reason: collision with root package name */
    public f f438712f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) fVar;
        return oy0.f.a(Integer.valueOf(this.f438710d), Integer.valueOf(d1Var.f438710d)) && oy0.f.a(this.f438711e, d1Var.f438711e) && oy0.f.a(this.f438712f, d1Var.f438712f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f438710d);
            e0 e0Var = this.f438711e;
            if (e0Var != null) {
                aVar.i(2, e0Var.computeSize());
                this.f438711e.writeFields(aVar);
            }
            f fVar = this.f438712f;
            if (fVar != null) {
                aVar.i(3, fVar.computeSize());
                this.f438712f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f438710d) + 0;
            e0 e0Var2 = this.f438711e;
            if (e0Var2 != null) {
                iE += gl5.a.i(2, e0Var2.computeSize());
            }
            f fVar2 = this.f438712f;
            return fVar2 != null ? iE + gl5.a.i(3, fVar2.computeSize()) : iE;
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
        d1 d1Var = (d1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            d1Var.f438710d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                e0 e0Var3 = new e0();
                if (bArr != null && bArr.length > 0) {
                    e0Var3.parseFrom(bArr);
                }
                d1Var.f438711e = e0Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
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
            d1Var.f438712f = fVar3;
        }
        return 0;
    }
}
