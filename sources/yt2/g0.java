package yt2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public s f439415d;

    /* renamed from: e, reason: collision with root package name */
    public s f439416e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) fVar;
        return oy0.f.a(this.f439415d, g0Var.f439415d) && oy0.f.a(this.f439416e, g0Var.f439416e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            s sVar = this.f439415d;
            if (sVar != null) {
                aVar.i(1, sVar.computeSize());
                this.f439415d.writeFields(aVar);
            }
            s sVar2 = this.f439416e;
            if (sVar2 != null) {
                aVar.i(2, sVar2.computeSize());
                this.f439416e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            s sVar3 = this.f439415d;
            int i17 = sVar3 != null ? 0 + gl5.a.i(1, sVar3.computeSize()) : 0;
            s sVar4 = this.f439416e;
            return sVar4 != null ? i17 + gl5.a.i(2, sVar4.computeSize()) : i17;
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
        g0 g0Var = (g0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                s sVar5 = new s();
                if (bArr != null && bArr.length > 0) {
                    sVar5.parseFrom(bArr);
                }
                g0Var.f439415d = sVar5;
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
            s sVar6 = new s();
            if (bArr2 != null && bArr2.length > 0) {
                sVar6.parseFrom(bArr2);
            }
            g0Var.f439416e = sVar6;
        }
        return 0;
    }
}
