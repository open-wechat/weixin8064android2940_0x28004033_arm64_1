package zj0;

import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import com.tencent.mm.maas_api.MJMediaItem;

/* loaded from: classes6.dex */
public abstract class j0 {
    public static final MJMediaItem a(MJAssetInfo mJAssetInfo) {
        u0 u0Var;
        kotlin.jvm.internal.o.g(mJAssetInfo, "<this>");
        if (mJAssetInfo.getIdentifierType() != xf.a.Filepath) {
            return null;
        }
        xf.c mediaType = mJAssetInfo.getMediaType();
        int i16 = mediaType == null ? -1 : i0.f445186a[mediaType.ordinal()];
        if (i16 == 1) {
            u0Var = u0.f445197e;
        } else {
            if (i16 != 2) {
                return null;
            }
            u0Var = u0.f445196d;
        }
        String identifier = mJAssetInfo.getIdentifier();
        kotlin.jvm.internal.o.f(identifier, "getIdentifier(...)");
        return new MJMediaItem(u0Var, identifier, null, 0, 0, 0, 60, null);
    }
}
