export const QUALIFICATION_VALUES = ['rettungshelfer', 'rettungssanitäter', 'rettungsassistent', 'notfallsanitäter', 'notarzt'] as const
export type Qualification = (typeof QUALIFICATION_VALUES)[number]

export const QUALIFICATION_OPTIONS: ReadonlyArray<{ value: Qualification; label: string }> = [
    { value: 'rettungshelfer', label: 'Rettungshelfer' },
    { value: 'rettungssanitäter', label: 'Rettungssanitäter' },
    { value: 'rettungsassistent', label: 'Rettungsassistent' },
    { value: 'notfallsanitäter', label: 'Notfallsanitäter' },
    { value: 'notarzt', label: 'Notfallarzt' },
]