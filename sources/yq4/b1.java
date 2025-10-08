package yq4;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes9.dex */
public class b1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f438696d;

    /* renamed from: e, reason: collision with root package name */
    public l0 f438697e;

    /* renamed from: f, reason: collision with root package name */
    public String f438698f;

    /* renamed from: g, reason: collision with root package name */
    public int f438699g;

    /* renamed from: h, reason: collision with root package name */
    public int f438700h;

    /* renamed from: i, reason: collision with root package name */
    public int f438701i;

    /* renamed from: m, reason: collision with root package name */
    public String f438702m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) fVar;
        return oy0.f.a(this.BaseRequest, b1Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f438696d), Integer.valueOf(b1Var.f438696d)) && oy0.f.a(this.f438697e, b1Var.f438697e) && oy0.f.a(this.f438698f, b1Var.f438698f) && oy0.f.a(Integer.valueOf(this.f438699g), Integer.valueOf(b1Var.f438699g)) && oy0.f.a(Integer.valueOf(this.f438700h), Integer.valueOf(b1Var.f438700h)) && oy0.f.a(Integer.valueOf(this.f438701i), Integer.valueOf(b1Var.f438701i)) && oy0.f.a(this.f438702m, b1Var.f438702m);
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
            aVar.e(2, this.f438696d);
            l0 l0Var = this.f438697e;
            if (l0Var != null) {
                aVar.i(3, l0Var.computeSize());
                this.f438697e.writeFields(aVar);
            }
            String str = this.f438698f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f438699g);
            aVar.e(6, this.f438700h);
            aVar.e(7, this.f438701i);
            String str2 = this.f438702m;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f438696d);
            l0 l0Var2 = this.f438697e;
            if (l0Var2 != null) {
                i17 += gl5.a.i(3, l0Var2.computeSize());
            }
            String str3 = this.f438698f;
            if (str3 != null) {
                i17 += gl5.a.j(4, str3);
            }
            int iE = i17 + gl5.a.e(5, this.f438699g) + gl5.a.e(6, this.f438700h) + gl5.a.e(7, this.f438701i);
            String str4 = this.f438702m;
            return str4 != null ? iE + gl5.a.j(8, str4) : iE;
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
        b1 b1Var = (b1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    b1Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                b1Var.f438696d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    l0 l0Var3 = new l0();
                    if (bArr2 != null && bArr2.length > 0) {
                        l0Var3.parseFrom(bArr2);
                    }
                    b1Var.f438697e = l0Var3;
                }
                return 0;
            case 4:
                b1Var.f438698f = aVar3.k(iIntValue);
                return 0;
            case 5:
                b1Var.f438699g = aVar3.g(iIntValue);
                return 0;
            case 6:
                b1Var.f438700h = aVar3.g(iIntValue);
                return 0;
            case 7:
                b1Var.f438701i = aVar3.g(iIntValue);
                return 0;
            case 8:
                b1Var.f438702m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
