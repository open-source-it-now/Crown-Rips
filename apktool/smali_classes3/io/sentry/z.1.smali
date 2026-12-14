.class public final synthetic Lio/sentry/z;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/util/l$a;


# instance fields
.field public final synthetic a:Lio/sentry/B;

.field public final synthetic b:Ljava/io/File;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/B;Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/z;->a:Lio/sentry/B;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/z;->b:Ljava/io/File;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/z;->a:Lio/sentry/B;

    .line 2
    .line 3
    iget-object p0, p0, Lio/sentry/z;->b:Ljava/io/File;

    .line 4
    .line 5
    check-cast p1, Lio/sentry/hints/l;

    .line 6
    .line 7
    invoke-static {v0, p0, p1}, Lio/sentry/B;->g(Lio/sentry/B;Ljava/io/File;Lio/sentry/hints/l;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
