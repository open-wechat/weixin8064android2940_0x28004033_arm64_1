package yt2;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes2.dex */
public class h extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f439417d;

    /* renamed from: e, reason: collision with root package name */
    public String f439418e;

    /* renamed from: f, reason: collision with root package name */
    public String f439419f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f439420g = false;

    /* renamed from: h, reason: collision with root package name */
    public int f439421h;

    /* renamed from: i, reason: collision with root package name */
    public String f439422i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h)) {
            return false;
        }
        h hVar = (h) fVar;
        return oy0.f.a(this.BaseResponse, hVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f439417d), Integer.valueOf(hVar.f439417d)) && oy0.f.a(this.f439418e, hVar.f439418e) && oy0.f.a(this.f439419f, hVar.f439419f) && oy0.f.a(Boolean.valueOf(this.f439420g), Boolean.valueOf(hVar.f439420g)) && oy0.f.a(Integer.valueOf(this.f439421h), Integer.valueOf(hVar.f439421h)) && oy0.f.a(this.f439422i, hVar.f439422i);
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
            aVar.e(2, this.f439417d);
            String str = this.f439418e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f439419f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.a(5, this.f439420g);
            aVar.e(6, this.f439421h);
            String str3 = this.f439422i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f439417d);
            String str4 = this.f439418e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f439419f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            int iA = i17 + gl5.a.a(5, this.f439420g) + gl5.a.e(6, this.f439421h);
            String str6 = this.f439422i;
            return str6 != null ? iA + gl5.a.j(7, str6) : iA;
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
        h hVar = (h) objArr[1];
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
                    hVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                hVar.f439417d = aVar3.g(iIntValue);
                return 0;
            case 3:
                hVar.f439418e = aVar3.k(iIntValue);
                return 0;
            case 4:
                hVar.f439419f = aVar3.k(iIntValue);
                return 0;
            case 5:
                hVar.f439420g = aVar3.c(iIntValue);
                return 0;
            case 6:
                hVar.f439421h = aVar3.g(iIntValue);
                return 0;
            case 7:
                hVar.f439422i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
