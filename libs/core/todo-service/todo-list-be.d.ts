type Nullable<T> = T | null | undefined
declare function KtSingleton<T>(): T & (abstract new() => any);
export declare namespace nl.project.todo_list_be.model {
    class CreateTodoDto {
        constructor(title: string, description?: Nullable<string>, done?: Nullable<boolean>);
        get title(): string;
        set title(value: string);
        get description(): Nullable<string>;
        set description(value: Nullable<string>);
        get done(): Nullable<boolean>;
        set done(value: Nullable<boolean>);
        copy(title?: string, description?: Nullable<string>, done?: Nullable<boolean>): nl.project.todo_list_be.model.CreateTodoDto;
        toString(): string;
        hashCode(): number;
        equals(other: Nullable<any>): boolean;
    }
    namespace CreateTodoDto {
        /** @deprecated $metadata$ is used for internal purposes, please don't use it in your code, because it can be removed at any moment */
        namespace $metadata$ {
            const constructor: abstract new () => CreateTodoDto;
        }
    }
}
export declare namespace nl.project.todo_list_be.model {
    class Todo {
        constructor(id: number | undefined, title: string, description: string, done?: boolean);
        get id(): number;
        set id(value: number);
        get title(): string;
        set title(value: string);
        get description(): string;
        set description(value: string);
        get done(): boolean;
        set done(value: boolean);
    }
    namespace Todo {
        /** @deprecated $metadata$ is used for internal purposes, please don't use it in your code, because it can be removed at any moment */
        namespace $metadata$ {
            const constructor: abstract new () => Todo;
        }
    }
}
export declare namespace nl.project.todo_list_be.model {
    class UpdateTodoDto {
        constructor(title?: Nullable<string>, description?: Nullable<string>, done?: Nullable<boolean>);
        get title(): Nullable<string>;
        set title(value: Nullable<string>);
        get description(): Nullable<string>;
        set description(value: Nullable<string>);
        get done(): Nullable<boolean>;
        set done(value: Nullable<boolean>);
        copy(title?: Nullable<string>, description?: Nullable<string>, done?: Nullable<boolean>): nl.project.todo_list_be.model.UpdateTodoDto;
        toString(): string;
        hashCode(): number;
        equals(other: Nullable<any>): boolean;
    }
    namespace UpdateTodoDto {
        /** @deprecated $metadata$ is used for internal purposes, please don't use it in your code, because it can be removed at any moment */
        namespace $metadata$ {
            const constructor: abstract new () => UpdateTodoDto;
        }
    }
}
export as namespace todo_list_be;