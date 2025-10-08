package zu;

import com.tencent.mm.sdk.platformtools.m2;
import ki5.v;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.u;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ v[] f447430b = {i0.d(new u(a.class, "persistenceCacheUnReadArticleMsgCnt", "getPersistenceCacheUnReadArticleMsgCnt()I", 0))};

    /* renamed from: a, reason: collision with root package name */
    public static final a f447429a = new a();

    /* renamed from: c, reason: collision with root package name */
    public static final bz.c f447431c = new bz.c(-1, "KEY_ECS_BOX_INFO_UNREAD_ARTICLE_MSG_CNT");

    /* renamed from: d, reason: collision with root package name */
    public static int f447432d = -1;

    public final void a(int i16) {
        m2.j("MicroMsg.BrandEcsCachedGetter", "updateCachedUnReadArticleMsgCnt cacheUnReadArticleMsgCnt:" + f447432d + " unReadArticleMsgCnt:" + i16, null);
        f447432d = i16;
        f447431c.c(this, f447430b[0], Integer.valueOf(i16));
    }
}
