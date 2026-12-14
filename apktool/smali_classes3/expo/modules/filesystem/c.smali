.class final Lexpo/modules/filesystem/c;
.super Lokio/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:J

.field private final b:Lkotlin/jvm/functions/Function2;

.field private c:J


# direct methods
.method public constructor <init>(Lokio/E;JLkotlin/jvm/functions/Function2;)V
    .locals 1

    .line 1
    const-string v0, "sink"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "progressListener"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Lokio/m;-><init>(Lokio/E;)V

    .line 12
    .line 13
    .line 14
    iput-wide p2, p0, Lexpo/modules/filesystem/c;->a:J

    .line 15
    .line 16
    iput-object p4, p0, Lexpo/modules/filesystem/c;->b:Lkotlin/jvm/functions/Function2;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public write(Lokio/h;J)V
    .locals 2

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lokio/m;->write(Lokio/h;J)V

    .line 7
    .line 8
    .line 9
    iget-wide v0, p0, Lexpo/modules/filesystem/c;->c:J

    .line 10
    .line 11
    add-long/2addr v0, p2

    .line 12
    iput-wide v0, p0, Lexpo/modules/filesystem/c;->c:J

    .line 13
    .line 14
    iget-object p1, p0, Lexpo/modules/filesystem/c;->b:Lkotlin/jvm/functions/Function2;

    .line 15
    .line 16
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    iget-wide v0, p0, Lexpo/modules/filesystem/c;->a:J

    .line 21
    .line 22
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-interface {p1, p2, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    return-void
.end method
