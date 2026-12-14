.class LC9/X;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:LD9/g;

.field private final b:LC9/Y;


# direct methods
.method public constructor <init>(LD9/g;LC9/Y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC9/X;->a:LD9/g;

    .line 5
    .line 6
    iput-object p2, p0, LC9/X;->b:LC9/Y;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LC9/X;->a:LD9/g;

    .line 2
    .line 3
    iget-object p0, p0, LC9/X;->b:LC9/Y;

    .line 4
    .line 5
    invoke-static {v0, p0}, LC9/Y;->R0(LD9/g;LC9/Y;)LC9/S;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
