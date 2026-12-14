.class final Lu6/o$h;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu6/o;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:I

.field final synthetic b:Lu6/o;


# direct methods
.method constructor <init>(Lu6/o;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu6/o$h;->b:Lu6/o;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/m;-><init>(ILo8/c;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lo8/c;)Lo8/c;
    .locals 0

    .line 1
    new-instance p1, Lu6/o$h;

    .line 2
    .line 3
    iget-object p0, p0, Lu6/o$h;->b:Lu6/o;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lu6/o$h;-><init>(Lu6/o;Lo8/c;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final invoke(LP9/O;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lu6/o$h;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    move-result-object p0

    check-cast p0, Lu6/o$h;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lu6/o$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LP9/O;

    check-cast p2, Lo8/c;

    invoke-virtual {p0, p1, p2}, Lu6/o$h;->invoke(LP9/O;Lo8/c;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lu6/o$h;->a:I

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v3, :cond_1

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto/16 :goto_2

    .line 19
    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lu6/o$h;->b:Lu6/o;

    .line 36
    .line 37
    invoke-static {p1}, Lu6/o;->n(Lu6/o;)LD6/h$a;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iput v3, p0, Lu6/o$h;->a:I

    .line 42
    .line 43
    invoke-static {p1, v1, p0}, Lu6/o;->l(Lu6/o;LD6/h$a;Lo8/c;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-ne p1, v0, :cond_3

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    :goto_0
    iget-object p1, p0, Lu6/o$h;->b:Lu6/o;

    .line 51
    .line 52
    invoke-static {p1}, Lu6/o;->o(Lu6/o;)LP9/x;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    invoke-interface {p1, v1}, LP9/x;->A(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lu6/o$h;->b:Lu6/o;

    .line 62
    .line 63
    invoke-virtual {p1}, Lu6/o;->isWideColorGamutEnabled()Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_4

    .line 68
    .line 69
    iget-object p1, p0, Lu6/o$h;->b:Lu6/o;

    .line 70
    .line 71
    invoke-static {p1}, Lu6/o;->m(Lu6/o;)Lcom/facebook/react/p;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p1, v3}, Landroid/view/Window;->setColorMode(I)V

    .line 80
    .line 81
    .line 82
    :cond_4
    iget-object p1, p0, Lu6/o$h;->b:Lu6/o;

    .line 83
    .line 84
    invoke-virtual {p1}, Lu6/o;->composeLaunchOptions()Landroid/os/Bundle;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    new-instance v1, Lcom/facebook/react/w;

    .line 89
    .line 90
    iget-object v4, p0, Lu6/o$h;->b:Lu6/o;

    .line 91
    .line 92
    invoke-virtual {v4}, Lu6/o;->getPlainActivity()Landroid/app/Activity;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    iget-object v5, p0, Lu6/o$h;->b:Lu6/o;

    .line 97
    .line 98
    invoke-virtual {v5}, Lu6/o;->getReactHost()Lcom/facebook/react/x;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    iget-object v6, p0, Lu6/o$h;->b:Lu6/o;

    .line 103
    .line 104
    invoke-virtual {v6}, Lu6/o;->getMainComponentName()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    invoke-direct {v1, v4, v5, v6, p1}, Lcom/facebook/react/w;-><init>(Landroid/app/Activity;Lcom/facebook/react/x;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 109
    .line 110
    .line 111
    const-class p1, Lcom/facebook/react/s;

    .line 112
    .line 113
    const-string v4, "e"

    .line 114
    .line 115
    invoke-virtual {p1, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p1, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 120
    .line 121
    .line 122
    iget-object v3, p0, Lu6/o$h;->b:Lu6/o;

    .line 123
    .line 124
    invoke-virtual {v3}, Lu6/o;->z()Lcom/facebook/react/s;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-virtual {p1, v3, v1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    iget-object p1, p0, Lu6/o$h;->b:Lu6/o;

    .line 132
    .line 133
    invoke-virtual {p1}, Lu6/o;->getMainComponentName()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    if-eqz p1, :cond_5

    .line 138
    .line 139
    iget-object p1, p0, Lu6/o$h;->b:Lu6/o;

    .line 140
    .line 141
    invoke-virtual {p1}, Lu6/o;->getMainComponentName()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    iput v2, p0, Lu6/o$h;->a:I

    .line 146
    .line 147
    const/4 v2, 0x0

    .line 148
    invoke-static {p1, v1, v2, p0}, Lu6/o;->s(Lu6/o;Ljava/lang/String;ZLo8/c;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    if-ne p0, v0, :cond_5

    .line 153
    .line 154
    :goto_1
    return-object v0

    .line 155
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 156
    .line 157
    return-object p0
.end method
