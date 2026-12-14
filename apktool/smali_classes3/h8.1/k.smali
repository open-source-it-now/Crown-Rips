.class public final Lh8/k;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Ljava/lang/Class;

.field private final b:[Lh8/h;

.field private final c:[Lh8/m;

.field private final d:[Lh8/j;

.field private final e:Lh8/k;


# direct methods
.method public constructor <init>(Ljava/lang/Class;[Lh8/h;[Lh8/m;[Lh8/j;Lh8/k;)V
    .locals 1

    .line 1
    const-string v0, "jClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "annotations"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "properties"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "functions"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lh8/k;->a:Ljava/lang/Class;

    .line 25
    .line 26
    iput-object p2, p0, Lh8/k;->b:[Lh8/h;

    .line 27
    .line 28
    iput-object p3, p0, Lh8/k;->c:[Lh8/m;

    .line 29
    .line 30
    iput-object p4, p0, Lh8/k;->d:[Lh8/j;

    .line 31
    .line 32
    iput-object p5, p0, Lh8/k;->e:Lh8/k;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final a()[Lh8/m;
    .locals 0

    .line 1
    iget-object p0, p0, Lh8/k;->c:[Lh8/m;

    .line 2
    .line 3
    return-object p0
.end method
