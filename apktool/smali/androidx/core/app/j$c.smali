.class public Landroidx/core/app/j$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/app/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field private final a:Landroidx/core/app/j;


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/core/app/j;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2}, Landroidx/core/app/j;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/core/app/j$c;->a:Landroidx/core/app/j;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a()Landroidx/core/app/j;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/core/app/j$c;->a:Landroidx/core/app/j;

    .line 2
    .line 3
    return-object p0
.end method

.method public b(Ljava/lang/CharSequence;)Landroidx/core/app/j$c;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/core/app/j$c;->a:Landroidx/core/app/j;

    .line 2
    .line 3
    iput-object p1, v0, Landroidx/core/app/j;->b:Ljava/lang/CharSequence;

    .line 4
    .line 5
    return-object p0
.end method
