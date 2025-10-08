package zt2;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes8.dex */
public class d extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f447388d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f447389e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d)) {
            return false;
        }
        d dVar = (d) fVar;
        return oy0.f.a(this.BaseRequest, dVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f447388d), Integer.valueOf(dVar.f447388d)) && oy0.f.a(this.f447389e, dVar.f447389e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f447388d);
            aVar.g(3, 8, this.f447389e);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f447388d) + gl5.a.g(3, 8, this.f447389e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f447389e.clear();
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
        d dVar = (d) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                dVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            dVar.f447388d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            c cVar = new c();
            if (bArr3 != null && bArr3.length > 0) {
                cVar.parseFrom(bArr3);
            }
            dVar.f447389e.add(cVar);
        }
        return 0;
    }
}
