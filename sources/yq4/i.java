package yq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class i extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f438757d;

    /* renamed from: e, reason: collision with root package name */
    public l0 f438758e;

    /* renamed from: f, reason: collision with root package name */
    public n0 f438759f;

    /* renamed from: g, reason: collision with root package name */
    public long f438760g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i)) {
            return false;
        }
        i iVar = (i) fVar;
        return oy0.f.a(this.f438757d, iVar.f438757d) && oy0.f.a(this.f438758e, iVar.f438758e) && oy0.f.a(this.f438759f, iVar.f438759f) && oy0.f.a(Long.valueOf(this.f438760g), Long.valueOf(iVar.f438760g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f438757d;
            if (str != null) {
                aVar.j(1, str);
            }
            l0 l0Var = this.f438758e;
            if (l0Var != null) {
                aVar.i(2, l0Var.computeSize());
                this.f438758e.writeFields(aVar);
            }
            n0 n0Var = this.f438759f;
            if (n0Var != null) {
                aVar.i(3, n0Var.computeSize());
                this.f438759f.writeFields(aVar);
            }
            aVar.h(4, this.f438760g);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f438757d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            l0 l0Var2 = this.f438758e;
            if (l0Var2 != null) {
                iJ += gl5.a.i(2, l0Var2.computeSize());
            }
            n0 n0Var2 = this.f438759f;
            if (n0Var2 != null) {
                iJ += gl5.a.i(3, n0Var2.computeSize());
            }
            return iJ + gl5.a.h(4, this.f438760g);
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
        i iVar = (i) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            iVar.f438757d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                l0 l0Var3 = new l0();
                if (bArr != null && bArr.length > 0) {
                    l0Var3.parseFrom(bArr);
                }
                iVar.f438758e = l0Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            iVar.f438760g = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            n0 n0Var3 = new n0();
            if (bArr2 != null && bArr2.length > 0) {
                n0Var3.parseFrom(bArr2);
            }
            iVar.f438759f = n0Var3;
        }
        return 0;
    }
}
