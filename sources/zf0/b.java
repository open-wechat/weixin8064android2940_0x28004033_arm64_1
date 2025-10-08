package zf0;

import com.tencent.wechat.aff.cara.CaraNativeLiveReddotProphetContextBase;

/* loaded from: classes9.dex */
public class b implements CaraNativeLiveReddotProphetContextBase {

    /* renamed from: a, reason: collision with root package name */
    public String f444486a;

    /* renamed from: b, reason: collision with root package name */
    public float f444487b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f444488c;

    /* renamed from: d, reason: collision with root package name */
    public int f444489d;

    /* renamed from: e, reason: collision with root package name */
    public int f444490e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f444491f;

    /* renamed from: g, reason: collision with root package name */
    public float f444492g;

    @Override // com.tencent.wechat.aff.cara.CaraNativeLiveReddotProphetContextBase
    public String anchor() {
        return this.f444486a;
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeLiveReddotProphetContextBase
    public int enterAction() {
        return this.f444490e;
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeLiveReddotProphetContextBase
    public boolean isHomePageLoaded() {
        return this.f444491f;
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeLiveReddotProphetContextBase
    public boolean isReddotScoreValid() {
        return this.f444488c;
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeLiveReddotProphetContextBase
    public float predictProbThreshold() {
        return this.f444492g;
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeLiveReddotProphetContextBase
    public int preloadControlFlag() {
        return this.f444489d;
    }

    @Override // com.tencent.wechat.aff.cara.CaraNativeLiveReddotProphetContextBase
    public float reddotScore() {
        return this.f444487b;
    }
}
