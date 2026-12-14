.class public final synthetic Lio/sentry/react/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/G1;


# instance fields
.field public final synthetic a:Lcom/facebook/react/bridge/ReadableMap;

.field public final synthetic b:Lcom/facebook/react/bridge/ReadableMap;


# direct methods
.method public synthetic constructor <init>(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/react/c;->a:Lcom/facebook/react/bridge/ReadableMap;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/react/c;->b:Lcom/facebook/react/bridge/ReadableMap;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/Y;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/react/c;->a:Lcom/facebook/react/bridge/ReadableMap;

    .line 2
    .line 3
    iget-object p0, p0, Lio/sentry/react/c;->b:Lcom/facebook/react/bridge/ReadableMap;

    .line 4
    .line 5
    invoke-static {v0, p0, p1}, Lio/sentry/react/n;->e(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lio/sentry/Y;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
