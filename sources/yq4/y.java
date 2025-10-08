package yq4;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class y extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f438826d;

    /* renamed from: e, reason: collision with root package name */
    public String f438827e;

    /* renamed from: f, reason: collision with root package name */
    public int f438828f;

    /* renamed from: g, reason: collision with root package name */
    public int f438829g;

    /* renamed from: h, reason: collision with root package name */
    public k0 f438830h;

    /* renamed from: i, reason: collision with root package name */
    public String f438831i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y)) {
            return false;
        }
        y yVar = (y) fVar;
        return oy0.f.a(this.BaseRequest, yVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f438826d), Integer.valueOf(yVar.f438826d)) && oy0.f.a(this.f438827e, yVar.f438827e) && oy0.f.a(Integer.valueOf(this.f438828f), Integer.valueOf(yVar.f438828f)) && oy0.f.a(Integer.valueOf(this.f438829g), Integer.valueOf(yVar.f438829g)) && oy0.f.a(this.f438830h, yVar.f438830h) && oy0.f.a(this.f438831i, yVar.f438831i);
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
            aVar.e(2, this.f438826d);
            String str = this.f438827e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f438828f);
            aVar.e(5, this.f438829g);
            k0 k0Var = this.f438830h;
            if (k0Var != null) {
                aVar.i(6, k0Var.computeSize());
                this.f438830h.writeFields(aVar);
            }
            String str2 = this.f438831i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f438826d);
            String str3 = this.f438827e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iE = i17 + gl5.a.e(4, this.f438828f) + gl5.a.e(5, this.f438829g);
            k0 k0Var2 = this.f438830h;
            if (k0Var2 != null) {
                iE += gl5.a.i(6, k0Var2.computeSize());
            }
            String str4 = this.f438831i;
            return str4 != null ? iE + gl5.a.j(7, str4) : iE;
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
        y yVar = (y) objArr[1];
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
                    yVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                yVar.f438826d = aVar3.g(iIntValue);
                return 0;
            case 3:
                yVar.f438827e = aVar3.k(iIntValue);
                return 0;
            case 4:
                yVar.f438828f = aVar3.g(iIntValue);
                return 0;
            case 5:
                yVar.f438829g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    k0 k0Var3 = new k0();
                    if (bArr2 != null && bArr2.length > 0) {
                        k0Var3.parseFrom(bArr2);
                    }
                    yVar.f438830h = k0Var3;
                }
                return 0;
            case 7:
                yVar.f438831i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
