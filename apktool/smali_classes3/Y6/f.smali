.class public final synthetic LY6/f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LY6/i;


# instance fields
.field public final synthetic b:Ljava/lang/reflect/Method;

.field public final synthetic c:Ljava/lang/Class;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/reflect/Method;Ljava/lang/Class;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY6/f;->b:Ljava/lang/reflect/Method;

    .line 5
    .line 6
    iput-object p2, p0, LY6/f;->c:Ljava/lang/Class;

    .line 7
    .line 8
    iput p3, p0, LY6/f;->d:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LY6/f;->b:Ljava/lang/reflect/Method;

    .line 2
    .line 3
    iget-object v1, p0, LY6/f;->c:Ljava/lang/Class;

    .line 4
    .line 5
    iget p0, p0, LY6/f;->d:I

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, LY6/i$a;->a(Ljava/lang/reflect/Method;Ljava/lang/Class;I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
