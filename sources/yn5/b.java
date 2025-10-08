package yn5;

/* loaded from: classes14.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f437923a;

    /* renamed from: b, reason: collision with root package name */
    public int f437924b;

    public void a(Object obj) {
        int i16 = this.f437924b;
        Object[] objArr = this.f437923a;
        if (objArr == null) {
            objArr = new Object[16];
            this.f437923a = objArr;
        } else if (i16 == objArr.length) {
            Object[] objArr2 = new Object[(i16 >> 2) + i16];
            System.arraycopy(objArr, 0, objArr2, 0, i16);
            this.f437923a = objArr2;
            objArr = objArr2;
        }
        objArr[i16] = obj;
        this.f437924b = i16 + 1;
    }
}
