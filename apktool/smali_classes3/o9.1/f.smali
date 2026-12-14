.class Lo9/f;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field private final a:LL8/a;

.field private final b:LL8/a;


# direct methods
.method public constructor <init>(LL8/a;LL8/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo9/f;->a:LL8/a;

    .line 5
    .line 6
    iput-object p2, p0, Lo9/f;->b:LL8/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lo9/f;->a:LL8/a;

    .line 2
    .line 3
    iget-object p0, p0, Lo9/f;->b:LL8/a;

    .line 4
    .line 5
    check-cast p1, LL8/m;

    .line 6
    .line 7
    check-cast p2, LL8/m;

    .line 8
    .line 9
    invoke-static {v0, p0, p1, p2}, Lo9/g;->d(LL8/a;LL8/a;LL8/m;LL8/m;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
