.class public final synthetic Lio/sentry/A;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/util/l$a;


# instance fields
.field public final synthetic a:Lio/sentry/B;

.field public final synthetic b:Ljava/lang/Throwable;

.field public final synthetic c:Ljava/io/File;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/B;Ljava/lang/Throwable;Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/A;->a:Lio/sentry/B;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/A;->b:Ljava/lang/Throwable;

    .line 7
    .line 8
    iput-object p3, p0, Lio/sentry/A;->c:Ljava/io/File;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/A;->a:Lio/sentry/B;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/A;->b:Ljava/lang/Throwable;

    .line 4
    .line 5
    iget-object p0, p0, Lio/sentry/A;->c:Ljava/io/File;

    .line 6
    .line 7
    check-cast p1, Lio/sentry/hints/l;

    .line 8
    .line 9
    invoke-static {v0, v1, p0, p1}, Lio/sentry/B;->h(Lio/sentry/B;Ljava/lang/Throwable;Ljava/io/File;Lio/sentry/hints/l;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
