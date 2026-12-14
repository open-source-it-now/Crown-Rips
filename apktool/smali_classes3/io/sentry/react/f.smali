.class public final synthetic Lio/sentry/react/f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/g2$a;


# instance fields
.field public final synthetic a:Lio/sentry/react/n;

.field public final synthetic b:Lcom/facebook/react/bridge/ReadableMap;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/react/n;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/react/f;->a:Lio/sentry/react/n;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/react/f;->b:Lcom/facebook/react/bridge/ReadableMap;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/w3;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/react/f;->a:Lio/sentry/react/n;

    .line 2
    .line 3
    iget-object p0, p0, Lio/sentry/react/f;->b:Lcom/facebook/react/bridge/ReadableMap;

    .line 4
    .line 5
    check-cast p1, Lio/sentry/android/core/SentryAndroidOptions;

    .line 6
    .line 7
    invoke-static {v0, p0, p1}, Lio/sentry/react/n;->k(Lio/sentry/react/n;Lcom/facebook/react/bridge/ReadableMap;Lio/sentry/android/core/SentryAndroidOptions;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
