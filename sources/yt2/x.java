package yt2;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes2.dex */
public class x extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f439501d;

    /* renamed from: e, reason: collision with root package name */
    public String f439502e;

    /* renamed from: f, reason: collision with root package name */
    public String f439503f;

    /* renamed from: g, reason: collision with root package name */
    public int f439504g;

    /* renamed from: h, reason: collision with root package name */
    public long f439505h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x)) {
            return false;
        }
        x xVar = (x) fVar;
        return oy0.f.a(this.BaseResponse, xVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f439501d), Integer.valueOf(xVar.f439501d)) && oy0.f.a(this.f439502e, xVar.f439502e) && oy0.f.a(this.f439503f, xVar.f439503f) && oy0.f.a(Integer.valueOf(this.f439504g), Integer.valueOf(xVar.f439504g)) && oy0.f.a(Long.valueOf(this.f439505h), Long.valueOf(xVar.f439505h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f439501d);
            String str = this.f439502e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f439503f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f439504g);
            aVar.h(6, this.f439505h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f439501d);
            String str3 = this.f439502e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f439503f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            return i17 + gl5.a.e(5, this.f439504g) + gl5.a.h(6, this.f439505h);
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
        x xVar = (x) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    xVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                xVar.f439501d = aVar3.g(iIntValue);
                return 0;
            case 3:
                xVar.f439502e = aVar3.k(iIntValue);
                return 0;
            case 4:
                xVar.f439503f = aVar3.k(iIntValue);
                return 0;
            case 5:
                xVar.f439504g = aVar3.g(iIntValue);
                return 0;
            case 6:
                xVar.f439505h = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
