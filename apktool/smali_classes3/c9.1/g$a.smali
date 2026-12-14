.class final Lc9/g$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc9/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final a:LC9/S;

.field private final b:I


# direct methods
.method public constructor <init>(LC9/S;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc9/g$a;->a:LC9/S;

    .line 5
    .line 6
    iput p2, p0, Lc9/g$a;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, Lc9/g$a;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public final b()LC9/S;
    .locals 0

    .line 1
    iget-object p0, p0, Lc9/g$a;->a:LC9/S;

    .line 2
    .line 3
    return-object p0
.end method
