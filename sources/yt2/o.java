package yt2;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class o extends yf5 {

    /* renamed from: d */
    public int f439462d;

    /* renamed from: e */
    public String f439463e;

    /* renamed from: f */
    public String f439464f;

    /* renamed from: g */
    public final LinkedList f439465g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o)) {
            return false;
        }
        o oVar = (o) fVar;
        return oy0.f.a(this.BaseResponse, oVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f439462d), Integer.valueOf(oVar.f439462d)) && oy0.f.a(this.f439463e, oVar.f439463e) && oy0.f.a(this.f439464f, oVar.f439464f) && oy0.f.a(this.f439465g, oVar.f439465g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f439465g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f439462d);
            String str = this.f439463e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f439464f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f439462d);
            String str3 = this.f439463e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f439464f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            return i17 + gl5.a.g(5, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        o oVar = (o) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                oVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            oVar.f439462d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            oVar.f439463e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            oVar.f439464f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            e0 e0Var = new e0();
            if (bArr3 != null && bArr3.length > 0) {
                e0Var.parseFrom(bArr3);
            }
            oVar.f439465g.add(e0Var);
        }
        return 0;
    }
}
