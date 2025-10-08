package yt2;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class m extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f439460d = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof m) && oy0.f.a(this.f439460d, ((m) fVar).f439460d);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((ll5.a) objArr[0]).g(1, 8, this.f439460d);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.f439460d) + 0;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f439460d.clear();
            hl5.a aVar = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar)) {
                if (!super.populateBuilderWithField(aVar, this, nextFieldNumber)) {
                    aVar.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar2 = (hl5.a) objArr[0];
        m mVar = (m) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar2.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            l lVar = new l();
            if (bArr2 != null && bArr2.length > 0) {
                lVar.parseFrom(bArr2);
            }
            mVar.f439460d.add(lVar);
        }
        return 0;
    }
}
