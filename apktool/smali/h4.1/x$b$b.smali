.class public final Lh4/x$b$b;
.super Lh4/x$b;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh4/x$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Lh4/x$b$c;


# direct methods
.method public constructor <init>(Lh4/x$b$c;)V
    .locals 1

    .line 1
    const-string v0, "keyword"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0}, Lh4/x$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lh4/x$b$b;->a:Lh4/x$b$c;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()Lh4/x$b$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lh4/x$b$b;->a:Lh4/x$b$c;

    .line 2
    .line 3
    return-object p0
.end method
