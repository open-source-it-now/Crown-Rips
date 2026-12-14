.class public final Lp2/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field private a:I

.field private final b:LM1/a;


# direct methods
.method public constructor <init>(ILM1/a;)V
    .locals 1

    .line 1
    const-string v0, "bitmap"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput p1, p0, Lp2/a;->a:I

    .line 10
    .line 11
    iput-object p2, p0, Lp2/a;->b:LM1/a;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final c()LM1/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lp2/a;->b:LM1/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public close()V
    .locals 0

    .line 1
    iget-object p0, p0, Lp2/a;->b:LM1/a;

    .line 2
    .line 3
    invoke-virtual {p0}, LM1/a;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g()I
    .locals 0

    .line 1
    iget p0, p0, Lp2/a;->a:I

    .line 2
    .line 3
    return p0
.end method
