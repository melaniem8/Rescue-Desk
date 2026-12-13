export const STATUS_VALUES = ['zero', 'one', 'two', 'three', 'four', 'five', 'six', 'seven', 'eight', 'nine'] as const
export type Status = (typeof STATUS_VALUES)[number]

export const STATUS_OPTIONS: ReadonlyArray<{ value: Status; label: string }> = [
    { value: 'zero', label: '0' },
    { value: 'one', label: '1' },
    { value: 'two', label: '2' },
    { value: 'three', label: '3' },
    { value: 'four', label: '4' },
    { value: 'five', label: '5' },
    { value: 'six', label: '6' },
    { value: 'seven', label: '7' },
    { value: 'eight', label: '8' },
    { value: 'nine', label: '9' },
]
