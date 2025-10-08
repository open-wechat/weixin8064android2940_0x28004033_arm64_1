package yq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class e extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public n0 f438713d;

    /* renamed from: e, reason: collision with root package name */
    public int f438714e;

    /* renamed from: f, reason: collision with root package name */
    public int f438715f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(this.f438713d, eVar.f438713d) && oy0.f.a(Integer.valueOf(this.f438714e), Integer.valueOf(eVar.f438714e)) && oy0.f.a(Integer.valueOf(this.f438715f), Integer.valueOf(eVar.f438715f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            n0 n0Var = this.f438713d;
            if (n0Var != null) {
                aVar.i(1, n0Var.computeSize());
                this.f438713d.writeFields(aVar);
            }
            aVar.e(2, this.f438714e);
            aVar.e(3, this.f438715f);
            return 0;
        }
        if (i16 == 1) {
            n0 n0Var2 = this.f438713d;
            return (n0Var2 != null ? 0 + gl5.a.i(1, n0Var2.computeSize()) : 0) + gl5.a.e(2, this.f438714e) + gl5.a.e(3, this.f438715f);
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
        e eVar = (e) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                eVar.f438714e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            eVar.f438715f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            n0 n0Var3 = new n0();
            if (bArr != null && bArr.length > 0) {
                n0Var3.parseFrom(bArr);
            }
            eVar.f438713d = n0Var3;
        }
        return 0;
    }
}
