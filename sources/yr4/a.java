package yr4;

import com.tencent.mm.repairer.config.location.RepairerConfigPOIDetailPrefetchListExpireSeconds;
import com.tencent.mm.repairer.group.RepairerGroupLocation;
import ur4.e;

/* loaded from: classes9.dex */
public abstract class a extends e implements c {
    @Override // ur4.g
    public String b() {
        return super.a();
    }

    @Override // ur4.g
    public Class e() {
        return RepairerGroupLocation.class;
    }

    @Override // ur4.d
    public Object h() {
        return String.valueOf(((RepairerConfigPOIDetailPrefetchListExpireSeconds) this).f181741a);
    }
}
