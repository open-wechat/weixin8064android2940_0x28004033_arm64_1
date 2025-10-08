package yt2;

import java.util.LinkedList;
import wq4.kd;
import wq4.yf5;

/* loaded from: classes4.dex */
public class q extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f439469d;

    /* renamed from: e, reason: collision with root package name */
    public String f439470e;

    /* renamed from: f, reason: collision with root package name */
    public String f439471f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f439472g;

    /* renamed from: h, reason: collision with root package name */
    public long f439473h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f439474i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public String f439475m;

    /* renamed from: n, reason: collision with root package name */
    public int f439476n;

    /* renamed from: o, reason: collision with root package name */
    public int f439477o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q)) {
            return false;
        }
        q qVar = (q) fVar;
        return oy0.f.a(this.BaseResponse, qVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f439469d), Integer.valueOf(qVar.f439469d)) && oy0.f.a(this.f439470e, qVar.f439470e) && oy0.f.a(this.f439471f, qVar.f439471f) && oy0.f.a(Boolean.valueOf(this.f439472g), Boolean.valueOf(qVar.f439472g)) && oy0.f.a(Long.valueOf(this.f439473h), Long.valueOf(qVar.f439473h)) && oy0.f.a(this.f439474i, qVar.f439474i) && oy0.f.a(this.f439475m, qVar.f439475m) && oy0.f.a(Integer.valueOf(this.f439476n), Integer.valueOf(qVar.f439476n)) && oy0.f.a(Integer.valueOf(this.f439477o), Integer.valueOf(qVar.f439477o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f439474i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f439469d);
            String str = this.f439470e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f439471f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.a(5, this.f439472g);
            aVar.h(6, this.f439473h);
            aVar.g(7, 8, linkedList);
            String str3 = this.f439475m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            aVar.e(9, this.f439476n);
            aVar.e(10, this.f439477o);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f439469d);
            String str4 = this.f439470e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f439471f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            int iA = i17 + gl5.a.a(5, this.f439472g) + gl5.a.h(6, this.f439473h) + gl5.a.g(7, 8, linkedList);
            String str6 = this.f439475m;
            if (str6 != null) {
                iA += gl5.a.j(8, str6);
            }
            return iA + gl5.a.e(9, this.f439476n) + gl5.a.e(10, this.f439477o);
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
        q qVar = (q) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    qVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                qVar.f439469d = aVar3.g(iIntValue);
                return 0;
            case 3:
                qVar.f439470e = aVar3.k(iIntValue);
                return 0;
            case 4:
                qVar.f439471f = aVar3.k(iIntValue);
                return 0;
            case 5:
                qVar.f439472g = aVar3.c(iIntValue);
                return 0;
            case 6:
                qVar.f439473h = aVar3.i(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    e0 e0Var = new e0();
                    if (bArr3 != null && bArr3.length > 0) {
                        e0Var.parseFrom(bArr3);
                    }
                    qVar.f439474i.add(e0Var);
                }
                return 0;
            case 8:
                qVar.f439475m = aVar3.k(iIntValue);
                return 0;
            case 9:
                qVar.f439476n = aVar3.g(iIntValue);
                return 0;
            case 10:
                qVar.f439477o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
