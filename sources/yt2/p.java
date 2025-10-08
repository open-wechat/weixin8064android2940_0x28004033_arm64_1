package yt2;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes2.dex */
public class p extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f439466d;

    /* renamed from: e, reason: collision with root package name */
    public int f439467e = 20;

    /* renamed from: f, reason: collision with root package name */
    public String f439468f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p)) {
            return false;
        }
        p pVar = (p) fVar;
        return oy0.f.a(this.BaseRequest, pVar.BaseRequest) && oy0.f.a(Long.valueOf(this.f439466d), Long.valueOf(pVar.f439466d)) && oy0.f.a(Integer.valueOf(this.f439467e), Integer.valueOf(pVar.f439467e)) && oy0.f.a(this.f439468f, pVar.f439468f);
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
            aVar.h(2, this.f439466d);
            aVar.e(3, this.f439467e);
            String str = this.f439468f;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f439466d) + gl5.a.e(3, this.f439467e);
            String str2 = this.f439468f;
            return str2 != null ? i17 + gl5.a.j(4, str2) : i17;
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
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                pVar.f439466d = aVar3.i(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                pVar.f439467e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            pVar.f439468f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr = (byte[]) linkedListJ.get(i18);
            jd jdVar3 = new jd();
            if (bArr != null && bArr.length > 0) {
                jdVar3.parseFrom(bArr);
            }
            pVar.BaseRequest = jdVar3;
        }
        return 0;
    }
}
