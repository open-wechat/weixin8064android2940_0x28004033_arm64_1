package yb;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.Executor;
import org.chromium.net.RequestFinishedInfo;

/* loaded from: classes15.dex */
public class a extends RequestFinishedInfo.Listener {
    public a(c cVar, Executor executor) {
        super(executor);
    }

    @Override // org.chromium.net.RequestFinishedInfo.Listener
    public void onRequestFinished(RequestFinishedInfo requestFinishedInfo) {
        String url = requestFinishedInfo.getUrl();
        RequestFinishedInfo.Metrics metrics = requestFinishedInfo.getMetrics();
        StringBuilder sb6 = new StringBuilder("url: ");
        sb6.append(url);
        sb6.append(", finish reason: ");
        sb6.append(requestFinishedInfo.getFinishedReason());
        sb6.append(" ");
        if (metrics.getDnsEnd() != null && metrics.getDnsStart() != null) {
            sb6.append("dns cost: ");
            sb6.append(metrics.getDnsEnd().getTime() - metrics.getDnsStart().getTime());
            sb6.append("ms ");
        }
        if (metrics.getSslStart() != null && metrics.getSslEnd() != null) {
            sb6.append("ssl cost: ");
            sb6.append(metrics.getSslEnd().getTime() - metrics.getSslStart().getTime());
            sb6.append("ms ");
        }
        if (metrics.getPushStart() != null && metrics.getPushEnd() != null) {
            sb6.append("push cost: ");
            sb6.append(metrics.getPushEnd().getTime() - metrics.getPushStart().getTime());
            sb6.append("ms ");
        }
        if (metrics.getRequestStart() != null && metrics.getRequestEnd() != null) {
            sb6.append("request cost: ");
            sb6.append(metrics.getRequestEnd().getTime() - metrics.getRequestStart().getTime());
            sb6.append("ms ");
        }
        if (metrics.getConnectStart() != null && metrics.getConnectEnd() != null) {
            sb6.append("connect cost: ");
            sb6.append(metrics.getConnectEnd().getTime() - metrics.getConnectEnd().getTime());
            sb6.append("ms ");
        }
        if (metrics.getSendingStart() != null && metrics.getSendingEnd() != null) {
            sb6.append("sending cost: ");
            sb6.append(metrics.getSendingStart().getTime() - metrics.getSendingEnd().getTime());
            sb6.append("ms ");
        }
        if (metrics.getTotalTimeMs() != null) {
            sb6.append("total cost: ");
            sb6.append(metrics.getTotalTimeMs());
            sb6.append("ms ");
        }
        m2.j("MicroMsg.CronetGlobalEngine", sb6.toString(), null);
    }
}
