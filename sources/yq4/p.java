package yq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class p extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public l0 f438795d;

    /* renamed from: e, reason: collision with root package name */
    public n0 f438796e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p)) {
            return false;
        }
        p pVar = (p) fVar;
        return oy0.f.a(this.f438795d, pVar.f438795d) && oy0.f.a(this.f438796e, pVar.f438796e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            l0 l0Var = this.f438795d;
            if (l0Var != null) {
                aVar.i(1, l0Var.computeSize());
                this.f438795d.writeFields(aVar);
            }
            n0 n0Var = this.f438796e;
            if (n0Var != null) {
                aVar.i(2, n0Var.computeSize());
                this.f438796e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            l0 l0Var2 = this.f438795d;
            int i17 = l0Var2 != null ? 0 + gl5.a.i(1, l0Var2.computeSize()) : 0;
            n0 n0Var2 = this.f438796e;
            return n0Var2 != null ? i17 + gl5.a.i(2, n0Var2.computeSize()) : i17;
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
        p pVar = (p) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                l0 l0Var3 = new l0();
                if (bArr != null && bArr.length > 0) {
                    l0Var3.parseFrom(bArr);
                }
                pVar.f438795d = l0Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            n0 n0Var3 = new n0();
            if (bArr2 != null && bArr2.length > 0) {
                n0Var3.parseFrom(bArr2);
            }
            pVar.f438796e = n0Var3;
        }
        return 0;
    }
}
