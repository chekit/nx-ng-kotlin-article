export default {
  input: './apps/todo-list-be/api/openapi.json',
  output: {
    clean: true,
    entryFile: true,
    path: './libs/core/models',
    fileName: {
      name: (name: string) => (name === 'index' ? 'index' : 'api-schema'),
      suffix: ''
    }
  },
  plugins: [
    '@hey-api/typescript'
  ]
};
