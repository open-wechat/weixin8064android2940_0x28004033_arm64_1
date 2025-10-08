package yt2;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes8.dex */
public class w extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f439497d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f439498e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f439499f;

    /* renamed from: g, reason: collision with root package name */
    public String f439500g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w)) {
            return false;
        }
        w wVar = (w) fVar;
        return oy0.f.a(this.BaseRequest, wVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f439497d), Integer.valueOf(wVar.f439497d)) && oy0.f.a(this.f439498e, wVar.f439498e) && oy0.f.a(this.f439499f, wVar.f439499f) && oy0.f.a(this.f439500g, wVar.f439500g);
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
            aVar.e(2, this.f439497d);
            aVar.g(3, 8, this.f439498e);
            String str = this.f439499f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f439500g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f439497d) + gl5.a.g(3, 8, this.f439498e);
            String str3 = this.f439499f;
            if (str3 != null) {
                i17 += gl5.a.j(4, str3);
            }
            String str4 = this.f439500g;
            return str4 != null ? i17 + gl5.a.j(5, str4) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f439498e.clear();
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
        w wVar = (w) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr2 != null && bArr2.length > 0) {
                    jdVar3.parseFrom(bArr2);
                }
                wVar.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            wVar.f439497d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                wVar.f439499f = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            wVar.f439500g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            u uVar = new u();
            if (bArr3 != null && bArr3.length > 0) {
                uVar.parseFrom(bArr3);
            }
            wVar.f439498e.add(uVar);
        }
        return 0;
    }
}
